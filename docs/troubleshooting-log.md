# Git 트러블슈팅 기록

## `git commit --amend`

### 참여자와 역할

한지원(Part A) — amend 실습 및 기록

### 상황

참여자와 실습 상황을 작성한 뒤 로컬 커밋 메시지를 `문서 수정`으로 남겼다. 어떤 문서를 왜 바꿨는지 알기 어려워 첫 푸시 전에 메시지를 고치기로 했다.

### 수행 절차

`feature/amend-practice`에서 수정 전 커밋의 해시를 저장하고, 추가로 파일을 스테이징하지 않은 상태에서 메시지를 고쳤다.

```console
$ git add docs/troubleshooting-log.md
$ git commit -m "문서 수정"
$ before=$(git rev-parse HEAD)
$ git log -1 --format='%h %s'
6107edb 문서 수정
$ git commit --amend -m "docs: amend 실습 참여자와 재현 상황 기록"
$ git log -1 --format='%h %s'
a34399f docs: amend 실습 참여자와 재현 상황 기록
$ git diff --exit-code "$before" HEAD
```

### 방법을 선택한 이유

수정 대상은 아직 푸시하지 않은 마지막 커밋의 메시지였다. `git commit --amend -m`을 사용하면 기존 문서 변경을 담은 커밋에 구체적인 메시지를 붙일 수 있다.

### 결과와 주의점

커밋 해시는 `6107edb`에서 `a34399f`로 바뀌었다. 두 커밋을 비교한 `git diff --exit-code`는 출력 없이 종료 코드 0을 반환해 파일 내용이 동일함을 확인했다.

amend는 마지막 커밋을 새 커밋으로 교체한다. 수정 전에 다른 파일을 스테이징하면 그 변경도 포함된다. 이미 공유한 커밋을 교체하면 팀원이 기준으로 삼은 이력과 어긋날 수 있어 이번 실습은 첫 푸시 전에 진행했다.

## `git reset --soft`

### 참여자와 역할

B(조성우)

### 상황

> throw new RuntimeException(e.getMessage()); 와 같이 원본 예외 트레이스를 지우는 버그 기능을 로컬에 커밋한 것을 뒤늦게 발견함.

```
woo@MacBook-Air-4 b2-2 % git log -p -n 1
commit ccab1f0f9de40124031f91c8690506f8f9ad3a4b (HEAD -> feature/reset-revert-example)
Author: jo.sw <chj6703@gmail.com>
Date:   Thu Dec 17 15:46:07 2026 +0900

    feat: TextReader 예외처리 기능 변경
    
    의도적인 실수 커밋 발생

diff --git a/code/reset-revert-example/TextReader.java b/code/reset-revert-example/TextReader.java
index 7c55c7e..f8bb30f 100644
--- a/code/reset-revert-example/TextReader.java
+++ b/code/reset-revert-example/TextReader.java
@@ -3,7 +3,12 @@ import java.nio.file.Files;
 import java.nio.file.Path;
 
 public class TextReader {
-  public static String readText(Path path) throws IOException {
-    return Files.readString(path);
+  // 실수: stacktrace 유실
+  public static String readText(Path path) {
+    try {
+      return Files.readString(path);
+    } catch (IOException e) {
+      throw new RuntimeException(e.getMessage()); // -----------< 이놈!!!!!!
+    }
   }
 }
```

### 수행 절차

> reset soft 실행하여 HEAD Commit 변경사항 1개만 취소하고 staged area로 옮김

```
woo@MacBook-Air-4 b2-2 % git reset --soft HEAD~1
woo@MacBook-Air-4 b2-2 % git log -n 2
commit 1e33e39bdcbfc9644e1e4dca0a830d3189add091 (HEAD -> feature/reset-revert-example)
Author: jo.sw <chj6703@gmail.com>
Date:   Thu Dec 17 15:39:02 2026 +0900

    feat: TextReader 추가 (reset-revert 예시용)
```

> 직접 수정 -> add -> commit 후 변경된 기록 확인

```
woo@MacBook-Air-4 b2-2 % git show
commit b197dd2c0db709efb705c0d1bfb6d8b17914c529 (HEAD -> feature/reset-revert-example)
Author: jo.sw <chj6703@gmail.com>
Date:   Thu Dec 17 15:54:39 2026 +0900

    fix: TextReader StackTrace 누락 수정

diff --git a/code/reset-revert-example/TextReader.java b/code/reset-revert-example/TextReader.java
index 7c55c7e..8165d21 100644
--- a/code/reset-revert-example/TextReader.java
+++ b/code/reset-revert-example/TextReader.java
@@ -3,7 +3,12 @@ import java.nio.file.Files;
 import java.nio.file.Path;
 
 public class TextReader {
-  public static String readText(Path path) throws IOException {
-    return Files.readString(path);
+  // 수정: stacktrace 보존
+  public static String readText(Path path) {
+    try {
+      return Files.readString(path);
+    } catch (IOException e) {
+      throw new RuntimeException(e); <------- 수정완료
+    }
   }
 }
```

### 방법을 선택한 이유

아직 push하지 않은 변경 커밋은 얼마든지 수정할 수 있음. 이 상황에선 복잡하게 revert를 해서 불필요하게 히스토리를 더럽히기보다 로컬에서 깔끔하게 reset해서 수정하는 것이 나음.

### 결과와 주의점

`--soft` 옵션으로 커밋만 취소되고 변경사항은 유지된 상태에서 수정 후 재커밋 완료.
이미 원격에 push된 커밋을 `reset` 후 force push하면 협업자 히스토리가 꼬여서 내 코드를 pull받지 못하므로, 로컬에만 있는 커밋에 사용해야 함.

## `git revert`

### 참여자와 역할

B(조성우)

### 상황

> 잘못된 커밋이 원격 브랜치에 올라간 것을 확인

![잘못 올라간 커밋 이미지](images/unwanted_commit_on_remote.png)

### 수행 절차

> 해당 커밋 hash 확인 (1c85c99)

```
woo@MacBook-Air-4 b2-2 % git log --oneline -2
1c85c99 (HEAD -> feature/reset-revert-example, origin/feature/reset-revert-example) feat: 예외처리시 원본 예외의 메
시지만 받도록 롤백 (의도적 실수, push 후 revert 실습용)
b197dd2 fix: TextReader StackTrace 누락 수정
```

> 해당 커밋을 기본 커밋 메시지로 취소 (revert commmit 생성)

```
woo@MacBook-Air-4 b2-2 % git revert 1c85c99 --no-edit
[feature/reset-revert-example 4e8c520] Revert "feat: 예외처리시 원본 예외의 메시지만 받도록 롤백 (의도적 실수, push 후 revert 실습용)"
 Date: Thu Dec 17 17:00:38 2026 +0900
 1 file changed, 1 insertion(+), 1 deletion(-)
```

> HEAD Commit이 바뀌었는지 확인. 이제 push하면, 동료는 이 최신본을 바로 내려받아 작업할 수 있음.

```
woo@MacBook-Air-4 b2-2 % git show                    
commit 4e8c520081507ed28b9172d58bb54962d356aba9 (HEAD -> feature/reset-revert-example)
Author: jo.sw <chj6703@gmail.com>
Date:   Thu Dec 17 17:00:38 2026 +0900

    Revert "feat: 예외처리시 원본 예외의 메시지만 받도록 롤백 (의도적 실수, push 후 revert 실습용)"
    
    This reverts commit 1c85c9997a0fed2606cc4a8be7c7dbe438683ba5.

diff --git a/code/reset-revert-example/TextReader.java b/code/reset-revert-example/TextReader.java
index 48f4e6a..8165d21 100644
--- a/code/reset-revert-example/TextReader.java
+++ b/code/reset-revert-example/TextReader.java
@@ -8,7 +8,7 @@ public class TextReader {
     try {
       return Files.readString(path);
     } catch (IOException e) {
-      throw new RuntimeException(e.getMessage());
+      throw new RuntimeException(e);
     }
   }
 }
```

### 방법을 선택한 이유

이 커밋을 reset 후 force push 하면 이미 해당 브랜치의 코드를 받아서 작업하는 동료가 내 코드를 병합할 수 없다.

따라서 실수 커밋을 취소하는 커밋을 새로 만들어야 한다. 직접 롤백하는 커밋을 만들어도 되지만, git의 revert를 사용하면 안전하게 git의 기능을 사용하여 실수 없이 안전하게 롤백할 수 있다.

### 결과와 주의점

문제의 커밋을 취소한 revert commit이 생성되고, 이것을 원격에 올리면 동료가 바로 pull받아 작업 가능.

revert commit의 이유를 상세하게 남기고 싶을 경우 --no-edit 옵션을 제외하거나, GUI로 작업할 경우 revert(기본 noedit 설정) -> amend commit 등으로 커밋 메시지를 정할 수 있다.

당연하지만 revert 커밋도 revert할 수 있음.

## `git stash`와 `git stash pop`

### 참여자와 역할

C(asdf422422)가 [충돌 기록 2](./conflict-resolution.md#충돌-기록-2)의 초안을 임시 저장하고, `main`에서 증빙 항목을 확인한 뒤 초안을 복구했다.

### 상황

별도 복제본의 `feature/conflict-2`에서 충돌 기록을 작성하던 중, `main`의 `SUBMISSION.md`에 어떤 제목이 있었는지 확인해야 했다. 브랜치를 전환해도 커밋하지 않은 수정이 따라갈 수 있어, 초안을 잠시 치우고 깨끗한 상태에서 원본을 확인하기로 했다.

### 수행 절차

1. 수정한 파일과 초안의 해시를 확인하고, 해당 파일만 설명을 붙여 임시 저장했다.

   ```bash
   git status --short --branch
   git hash-object docs/conflict-resolution.md
   git stash push -m "충돌 기록 2 초안" -- docs/conflict-resolution.md
   git stash list
   git status --short
   ```

   목록에 `stash@{0}: On feature/conflict-2: 충돌 기록 2 초안`이 생겼고, `git status --short`에는 변경 파일이 없었다.

2. [실습 당시의 `main` (`7615a3f`)](https://github.com/b2-2-trio/b2-2/blob/7615a3f4c4522e6a1c2ea2a505bb66c5d7a19630/SUBMISSION.md#L25)에서 ‘로그 텍스트 또는 스크린샷 링크’라는 제목을 확인하고 작업 브랜치로 돌아왔다. [PR #9 병합 후](https://github.com/b2-2-trio/b2-2/blob/d47c7a0b7e55d34595726974d3edbc513a9b6003/SUBMISSION.md#L25)에는 같은 위치에 ‘충돌 해결 커밋 및 PR 링크’가 표시된다.

   ```bash
   git switch main
   git status --short --branch
   tail -n 3 SUBMISSION.md
   git switch feature/conflict-2
   ```

3. 저장한 변경이 `docs/conflict-resolution.md` 한 파일에 16줄을 추가한 초안임을 확인한 뒤 복구했다.

   ```bash
   git stash show --stat 'stash@{0}'
   git stash pop 'stash@{0}'
   git hash-object docs/conflict-resolution.md
   git status --short --branch
   git stash list
   ```

### 방법을 선택한 이유

아직 해결 과정과 검증 결과를 쓰기 전이라 초안을 커밋하지 않고 작업을 이어 가려고 `stash push`를 사용했다. 한 번만 복구할 초안이므로 적용에 성공하면 목록에서도 제거하는 `pop`을 선택했다.

### 결과와 주의점

저장 직전과 복구 직후의 파일 해시가 모두 `e7e64734f906abf9017602363707d53f49198956`로 같았다. 초안은 스테이징하지 않은 수정 상태로 돌아왔고, `git stash list`는 비어 있었다.

- stash 목록은 브랜치 간에 공유되므로 복구할 브랜치와 저장 항목을 먼저 확인한다.
- 기본 `stash push`는 추적하지 않는 파일을 제외한다. 새 파일도 함께 보관하려면 `-u`를 사용한다.
- `pop` 중 충돌이 나면 항목이 목록에 남는다. 충돌을 해결하고 복구 내용을 검증한 뒤 해당 항목을 `git stash drop`으로 삭제한다.
