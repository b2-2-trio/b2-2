# B2-2 Git 협업 제출물

**팀명** b2-2-trio · **저장소** [github.com/b2-2-trio/b2-2](https://github.com/b2-2-trio/b2-2)

## 팀원별 기여

| 팀원 | 담당 작업 | Issue | PR |
| --- | --- | --- | --- |
| A · 한지원 (`jwhan12`) | 저장소 초기 구성, 브랜치·커밋 규칙 및 `main` 보호 규칙 문서화 | [#1](https://github.com/b2-2-trio/b2-2/issues/1) | [#2](https://github.com/b2-2-trio/b2-2/pull/2) |
| A · 한지원 | 첫 푸시 전 `amend`로 커밋 메시지 수정 및 파일 내용 비교 | [#17](https://github.com/b2-2-trio/b2-2/issues/17) | [#10](https://github.com/b2-2-trio/b2-2/pull/10) |
| A · 한지원 | GitHub Flow와 `amend` 학습노트 작성, README에 팀원별 학습노트 목차 추가 | [#19](https://github.com/b2-2-trio/b2-2/issues/19) | [#18](https://github.com/b2-2-trio/b2-2/pull/18) |
| B · 조성우 (`vact19`) | PR 양식과 리뷰 규칙 작성, 협업 가이드 충돌 해결 | [#3](https://github.com/b2-2-trio/b2-2/issues/3) | [#4](https://github.com/b2-2-trio/b2-2/pull/4) |
| B · 조성우 | [TextReader](./src/reset-revert-example/TextReader.java) 예제로 `reset`과 `revert` 실습, Git 협업 학습노트 작성 | [#7](https://github.com/b2-2-trio/b2-2/issues/7) | [#8](https://github.com/b2-2-trio/b2-2/pull/8) |
| C · 박서현 (`asdf422422`) | 충돌 공유·해결·검증 절차와 기록 규칙 작성 | [#5](https://github.com/b2-2-trio/b2-2/issues/5) | [#6](https://github.com/b2-2-trio/b2-2/pull/6) |
| C · 박서현 | `SUBMISSION.md`에서 두 번째 충돌 재현 및 해결 | [#11](https://github.com/b2-2-trio/b2-2/issues/11) | [#9](https://github.com/b2-2-trio/b2-2/pull/9) |
| C · 박서현 | 충돌 해결 과정과 `stash` 실습 기록, 최종 병합 결과와 실습 기준 커밋 보완 | [#12](https://github.com/b2-2-trio/b2-2/issues/12), [#13](https://github.com/b2-2-trio/b2-2/issues/13) | [#14](https://github.com/b2-2-trio/b2-2/pull/14) |
| C · 박서현 | 팀원별 기여와 Git 협업 증빙 정리, 충돌 해결과 `stash` 학습노트 작성 및 README 목차에 추가 | [#15](https://github.com/b2-2-trio/b2-2/issues/15) | [#16](https://github.com/b2-2-trio/b2-2/pull/16) |

## 협업 문서

- [팀 협업 가이드](./docs/CONTRIBUTING.md) · [PR 양식](./.github/pull_request_template.md)
- [충돌 해결 기록](./docs/conflict-resolution.md) · [Git 트러블슈팅 기록](./docs/troubleshooting-log.md)
- [한지원의 Git 협업 학습 노트](./docs/notes/한지원-학습노트.md)
- [조성우의 Git 협업 학습 노트](./docs/notes/조성우-학습노트.md)
- [박서현의 Git 협업 학습 노트](./docs/notes/박서현-학습노트.md)

### Git 트러블슈팅

| 실습 기록 | 확인 결과 |
| --- | --- |
| [`git commit --amend`](./docs/troubleshooting-log.md#git-commit---amend) | `6107edb`의 메시지를 수정해 `a34399f`를 만들었다. 두 커밋의 파일 내용은 같았다. |
| [`git reset --soft`](./docs/troubleshooting-log.md#git-reset---soft) | 로컬 커밋을 취소하고 남아 있던 변경을 수정해 원본 예외를 보존했다(`b197dd2`). |
| [`git revert`](./docs/troubleshooting-log.md#git-revert) | 원격에 공유한 `1c85c99`를 `4e8c520`으로 되돌려 예외 처리 코드를 복구했다. |
| [`git stash`와 `git stash pop`](./docs/troubleshooting-log.md#git-stash와-git-stash-pop) | 브랜치를 전환하기 전에 저장한 초안과 복구한 파일의 해시가 일치했다. |

## Git 히스토리 증빙

### 충돌 해결 커밋 및 PR 링크

| 충돌 기록 | 해결 내용 | 작업 브랜치에서 해결 | PR | `main`에 병합 |
| --- | --- | --- | --- | --- |
| [1. 협업 가이드](./docs/conflict-resolution.md#충돌-기록-1) | `docs/CONTRIBUTING.md`에 기존 브랜치·커밋 규칙과 새 PR·리뷰 규칙을 함께 반영했다. | [`8c3c26b`](https://github.com/b2-2-trio/b2-2/commit/8c3c26b29f58583ee439394f33f324d28b446f77) | [#4](https://github.com/b2-2-trio/b2-2/pull/4) | [`5bafd5c`](https://github.com/b2-2-trio/b2-2/commit/5bafd5c9cdc10d3f5f966911dafe98041cee7d96) |
| [2. 제출물 목록](./docs/conflict-resolution.md#충돌-기록-2) | `SUBMISSION.md`에서 서로 다르게 작성한 두 제목 중 ‘충돌 해결 커밋 및 PR 링크’를 유지했다. | [`0a6ff6c`](https://github.com/b2-2-trio/b2-2/commit/0a6ff6cddac3efcda2837797f1ecce52b161c42b) | [#9](https://github.com/b2-2-trio/b2-2/pull/9) | [`d47c7a0`](https://github.com/b2-2-trio/b2-2/commit/d47c7a0b7e55d34595726974d3edbc513a9b6003) |

### 커밋 및 브랜치 병합 이력

[Git 로그 전문](./docs/git-history.txt)은 2026-12-20에 `git log --oneline --graph --all`로 수집했다.
당시 `origin/main`의 [`baa9415`](https://github.com/b2-2-trio/b2-2/commit/baa94154559182d5d50f65daa6cded211ad54999)까지 27개 커밋과 PR #14 작업 브랜치의 3개 커밋이 포함돼 있다.

`main`에는 초기 구성(#2), PR·리뷰 규칙(#4), 충돌 대응 규칙(#6), `reset`·`revert` 실습(#8), 두 번째 충돌 해결(#9), `amend` 실습(#10) 순으로 병합됐다.
로그 수집 후에는 충돌 해결·`stash` 기록 보완(#14)과 한지원 학습노트·README 목차 추가(#18)가 차례로 병합됐다.
