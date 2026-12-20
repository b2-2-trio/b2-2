# 충돌 해결 기록

## 충돌 기록 1

### 참여자

A(한지원)의 변경한 line을 B(조성우)가 수정함으로써 발생함.

### 관련 브랜치와 파일

`feature/pr-issue-rule-and-confilct1`

`B2-2/result/b2-2/docs/CONTRIBUTING.md`

### 충돌 상황

충돌을 의도적으로 발생시키기 위해 현재 main의 HEAD인 035accf(Merge pull request #2...)가 아닌 
최초 커밋 Initial Commit에서 브랜치를 생성하여 작업함.

역할분배 문서 자체만 보면

1. branch protection rule이 없는 상태에서 먼저 프로젝트 뼈대를 만들고
2. branch protection rule을 적용한 다음
3. A의 작업결과를 push-pr 후 merge
4. B는 A의 작업결과가 merge되기 직전 커밋(1번 상황)에서 작업한 후, A가 작업한 것과 같은 파일을 다른 내용으로 수정.
5. 그 다음 B는 로컬에서 A의 작업을 merge하고 충돌 확인

위 상황이 의도된 것으로 보이는데, 파일 생성 커밋과 문서화 내용 작성 커밋이 한 번에 묶인 상황이라 위 시나리오대로 한 것이 아니고, 최초 커밋에서 시작해서 CONTRIBUTING.md의 내용을 똑같이 생성한 다음 수정하는 식으로 의도적으로 충돌을 일으킴.

과제 진행에 문제있는 상황은 아니나 이후 혼란이 있을 수 있어 기록함.

### 해결 과정과 선택 이유

아래 `### 결과와 증빙`의 코드블록에서 볼 수 있듯이, 이번 변경은 내가 A의 변경작업을 이미 알고있는 상황에서 텍스트를 덮어썼기 때문에 내 변경만 일방적으로 채택("===="와 >>>> 사이 모두 삭제)를 하면 정상 동작함.

A의 작업결과를 모르는 상황에서는 "===="를 사이에 둔 나(B)와 A의 변경사항을 비교해서 분석한 뒤, 단순 추가라면 A의 내용과 나의 내용을 모두 보존하고, 서로 다른 방향으로 변경했다면 상의 후 합의하에 적절한 변경이 필요하다.

### 결과와 증빙

머지 당시의 코드블록

```txt
<<<<<<< ours
타입을 붙였더라도 설명이 모호하면 금지한다. 예를 들어 `docs: 문서 수정` 대신 `docs: GitHub Flow와 커밋 메시지 규칙 작성`처럼 충돌한다.

## Issue와 PR 연결

`#{이슈번호}`와 같이 자동 연결하거나, `Closed #{이슈번호}`와 같이 등록하여 Merge 시 자동으로 이슈가 닫히도록 설정한다.

## PR 작성 및 병합

### PR 작성 템플릿

PR 작성 규칙은 `.github/pull_request_template.md`를 참고하여 관련이슈 - What - Why - How 를 포함하여 작성한다.

### 병합 규칙

리뷰어는 작업 내용을 모두 리뷰하고, 수정이 필요할 경우 `request changes`로 변경을 요청한 뒤 변경 반영까지 확인한 후 수정한다.

PR 게시자는 PR이 승인되면 PR 게시자가 직접 머지를 실행한다.

예정된 담당자별 이슈/PR, 리뷰어 등은 아래 표에 정리함. 

| Issue | 담당 | PR 작업 내용 | 리뷰어 |
| :--- | :--- | :--- | :--- |
| 01 | A | 브랜치·커밋 규칙, 유틸 함수, 공통 파일 수정 | B |
| 02 | B | PR·리뷰 규칙, 유틸 함수, 충돌 #1 해결 | C |
| 03 | C | 충돌 대응 규칙, 유틸 함수, 충돌 #2 해결 | A |
| 04 | A | `amend` 실습 및 해결 기록 | C |
| 05 | B | `reset`/`revert` 실습 및 충돌 기록 | A |
| 06 | C | `stash` 실습 및 충돌 기록, `README` 정리 | B |
| 07 | C | 최종 `SUBMISSION.md` 및 증빙 정리 | A, B |

## 코드 리뷰 규칙

### 리뷰 작성자 가이드

[ ] 해당 코드가 단일 책임 원칙을 준수하는 위치에 작성되어 있는가?
[ ] 에러가 발생할 경우 해당 상황의 원인을 로깅하고, 사용자에게 적절한 피드백을 줄 수 있도록 안내되어 있는가?
[ ] 코드 자체만 봤을때 이해가 가능하거나, 적어도 그를 설명하기 위한 주석이나 별도 문서가 있는가?
...

리뷰어는 위의 체크사항을 검토하고, 설명 및 개선이 필요한 점이 있다면 즉시 승인하기 전 설명을 PR 댓글로 요청한다.

> [예시]: 함수 이름이 execute()으로 모호하며, 1500줄 정도로 길이가 너무 깁니다. 함수 시그니처로 역할을 파악할 수 있도록 수정이 필요할 것으로 보입니다.

### 작성자/리뷰어 간 상호작용 원칙

- 리뷰어는 위와 같이 사실에 기반한 영향력을 근거로 코드를 평가하며, 작성자 당사자를 향한 평가는 금지한다.
- PR 작성자는 리뷰어의 평가가 자신이 아닌 자신의 작업물에 대한 평가임을 인지하고, 리뷰어와 함께 제품을 발전시켜야 한다.

## 충돌 대응 절차

1 [ ] PR 본문 필수 항목 정의(What/Why/How)
2 [ ] Issue와 PR 연동 규칙 작성
3 [ ] PR 병합 및 승인 조건 작성
4 [ ] 코드 리뷰 최소 품질 기준 작성
5 [ ] 실질적인 리뷰 코멘트 예시 작성
[ ] 리뷰어와 작성자 간 상호작용 규칙 작성
======
타입을 붙였더라도 설명이 모호하면 금지한다. 예를 들어 `docs: 문서 수정` 대신 `docs: GitHub Flow와 커밋 메시지 규칙 작성`처럼 작성한다.

## Issue와 PR 연결

## PR 작성 및 병합

## 코드 리뷰 규칙

## 충돌 대응 절차
>>>>>>> theirs
```

```bash
woo@MacBook-Air-4 b2-2 % git merge main
Auto-merging docs/CONTRIBUTING.md
CONFLICT (add/add): Merge conflict in docs/CONTRIBUTING.md
Automatic merge failed; fix conflicts and then commit the result.
```

### 배운 점

머지를 의도적으로 발생시키기 위한 방법을 고민하다가, 

1. Confilict 재현을 위해 main에서 initial commit으로 hard reset후 branch를 생성하는 방안을 고려했었는데, AI의 조언에 따라 Reset 없이 `git switch -c {브랜치명} {커밋해시}` 방식을 통해 특정 커밋에서 브랜치를 생성할 수 있다는 것을 배웠다.

2. 또한 파일의 변경이 아니라 "추가한 커밋" 끼리의 충돌이라 어떻게 판정이 될지 궁금했는데, "수정 커밋"과 동일하게 양쪽 변경사항을 종합해서 깨지는 line만 별도 충돌 처리되어 "수정 커밋"끼리의 충돌 해결 방식과 결국 똑같아진다는 것을 알게 되었다. 

## 충돌 기록 2

### 참여자

- A(한지원)는 [PR #2](https://github.com/b2-2-trio/b2-2/pull/2)에서 제출물 목록에 로그나 스크린샷을 첨부할 항목을 만들었다.
- C(asdf422422)는 [PR #9](https://github.com/b2-2-trio/b2-2/pull/9)에서 충돌 해결 커밋과 PR을 연결할 항목을 만들고 충돌을 해결했다.

### 관련 브랜치와 파일

- 작업 브랜치 `feature/conflict-2`에 `origin/main`을 병합했다.
- 충돌 파일은 저장소 루트의 [SUBMISSION.md](../SUBMISSION.md)였다.

### 충돌 상황

공통 조상 `93045e0`에는 `SUBMISSION.md`가 없었다. A와 C가 같은 경로에 파일을 각각 추가하면서 ‘Git 히스토리 증빙’ 아래의 제목을 다르게 작성했다. PR #2가 먼저 병합된 뒤 C가 `origin/main`을 가져오자 Git이 두 파일을 자동으로 합치지 못했다(`add/add`).

> ```text
> <<<<<<< HEAD
> ### 충돌 해결 커밋 및 PR 링크
> =======
> ### 로그 텍스트 또는 스크린샷 링크
> >>>>>>> origin/main
> ```

### 해결 과정과 선택 이유

PR #9 본문에서는 두 항목을 함께 두자고 제안했다. 실제 [해결 커밋 `0a6ff6c`](https://github.com/b2-2-trio/b2-2/commit/0a6ff6cddac3efcda2837797f1ecce52b161c42b)에는 C의 제목만 남았다. 커밋 링크로 변경 내용을, PR 링크로 제안과 리뷰 과정을 직접 확인할 수 있어 충돌 해결을 증빙하기에 적합하다.

아래는 별도 복제본에서 같은 충돌을 재현하고 원격 해결본과 대조할 때 실행한 명령이다. 작업 브랜치는 `dedb1c2`, `origin/main`은 `7615a3f`에서 시작했다.

```bash
git merge origin/main
git status --short
git diff --name-only --diff-filter=U
git show :2:SUBMISSION.md
git show :3:SUBMISSION.md
```

`git status --short`에서 `SUBMISSION.md`만 `AA`(양쪽 브랜치에서 각각 추가)로 표시됐다. 현재 브랜치(`:2:`)와 `origin/main`(`:3:`)의 파일을 비교하니 증빙 제목 한 줄만 달랐다.

`git restore --ours -- SUBMISSION.md`로 현재 브랜치인 `feature/conflict-2`의 파일 전체를 채택했다. 이때 충돌 마커가 사라지고 ‘충돌 해결 커밋 및 PR 링크’ 제목이 남았다. 이어서 `git add SUBMISSION.md`로 선택한 내용을 스테이징해 Git에 충돌 해결을 기록했다.

```bash
git restore --ours -- SUBMISSION.md
git add SUBMISSION.md
git diff --name-only --diff-filter=U
git diff --cached --check origin/main
git diff --cached --exit-code 0a6ff6c
```

### 결과와 증빙

미해결 파일과 새 공백 오류가 없었고, 스테이징한 전체 내용이 해결 커밋과 일치했다. [병합 직후의 SUBMISSION.md](https://github.com/b2-2-trio/b2-2/blob/0a6ff6cddac3efcda2837797f1ecce52b161c42b/SUBMISSION.md#L23-L25)의 마지막 부분은 다음과 같다.

```markdown
## Git 히스토리 증빙

### 충돌 해결 커밋 및 PR 링크
```

`0a6ff6c`에서 `main`의 변경을 `feature/conflict-2`에 반영하고 충돌을 해결했다. 이후 [PR #9](https://github.com/b2-2-trio/b2-2/pull/9)가 [커밋 `d47c7a0`](https://github.com/b2-2-trio/b2-2/commit/d47c7a0b7e55d34595726974d3edbc513a9b6003)으로 `main`에 병합됐다. 아래 명령이 출력 없이 종료 코드 0을 반환해 최종 병합본에도 같은 증빙 제목이 유지됐음을 확인했다.

```bash
git diff --exit-code 0a6ff6c d47c7a0 -- SUBMISSION.md
```

### 배운 점

새 파일도 두 브랜치에서 같은 경로에 서로 다른 내용으로 추가하면 충돌할 수 있다. 공통 양식은 먼저 `main`에 병합하고, 팀원들은 그 커밋에서 브랜치를 만든 뒤 담당 항목을 나눠 편집한다. 해결 후에는 PR에 제안한 내용과 실제 커밋의 차이도 확인한다.
