---
schema_version: 1
platform: "백준"
title: "N과 M (2)"
problem_url: "https://acmicpc.net/problem/15650"
notion_page_url: ""
legacy_title: ""
problem_id: "15650"
difficulty: "Silver III"
topics: ["백트래킹", "조합"]
study_group: ""
result: "Accepted"
solved_at: "2026-12-06"
retry_needed: false
retry_at: ""
language: ["Java"]
complexity: "시간 O(Σ(k=0..M) C(N,k) + M·C(N,M)), 추가 공간 O(M)"
time_minutes: ""
code_url: "https://github.com/haram8009/Algorithm/blob/main/%EB%B0%B1%EC%A4%80/Silver/15650.%E2%80%85N%EA%B3%BC%E2%80%85M%E2%80%85%EF%BC%882%EF%BC%89/N%EA%B3%BC%E2%80%85M%E2%80%85%EF%BC%882%EF%BC%89.java"
---

## 문제 요약

1부터 N까지의 자연수에서 서로 다른 M개를 골라 오름차순 수열을 모두 출력한다. 수열 자체도 사전 순으로 출력해야 하며, 입력 범위는 1 ≤ M ≤ N ≤ 8이다.

## 코드의 접근

길이가 M인 `numbers` 배열에 현재 선택한 수를 저장한다. `dfs(depth, start)`는 앞에서 `depth`개를 고른 상태에서 다음에 고를 수의 최솟값을 `start`로 받는다. 처음에는 `dfs(0, 1)`을 호출하고, 현재 깊이에서 `start`부터 N까지 차례로 골라 `dfs(depth + 1, i + 1)`로 내려간다. `depth == M`이면 배열을 출력한다.

```java
for (int i = start; i <= n; i++) {
    numbers[depth] = i;
    dfs(depth + 1, i + 1);
}
```

## 핵심 원리

다음 호출의 시작값을 `i + 1`로 정하므로 이후에 선택되는 수는 항상 직전 수보다 크다. 따라서 같은 수를 다시 고르거나, 같은 조합을 다른 순서로 출력할 수 없다. 각 깊이에서 후보를 작은 수부터 순회하므로 완성된 수열도 사전 순으로 나온다. 방문 배열을 따로 둘 필요가 없다.

## 커밋에서 확인한 변경과 주의점

이번 기간에는 Java 풀이와 README가 한 커밋에서 처음 추가됐다. 별도의 수정 이력은 확인되지 않았다. `start`를 현재 선택한 `i`가 아닌 `i + 1`로 넘겨야 중복 없는 오름차순 수열이 된다. 코드에서는 각 숫자 뒤에 공백을 하나 출력한 후 줄을 바꾼다.

## 복잡도

N은 고를 수 있는 자연수의 개수, M은 수열 길이다. 깊이 k의 상태는 길이 k인 증가 수열에 대응하므로 탐색 상태 수는 `Σ(k=0..M) C(N,k)`이다. 완성된 `C(N,M)`개 수열을 각각 M개 숫자로 출력하므로 전체 시간은 `O(Σ(k=0..M) C(N,k) + M·C(N,M))`이다. 출력 결과를 제외한 추가 공간은 길이 M의 배열과 최대 깊이 M의 재귀 스택으로 `O(M)`이다.

## 한 줄 인사이트

증가하는 조합을 열거할 때 다음 탐색의 시작값을 직전에 고른 수보다 하나 크게 두면 중복 제거와 정렬 조건을 함께 만족한다.

## 복습 질문

- [ ] `dfs(depth + 1, i + 1)`이 같은 조합의 중복 출력을 막는 이유를 설명할 수 있는가?
- [ ] 후보를 작은 수부터 고르면 완성된 수열이 사전 순으로 나오는 이유는 무엇인가?
- [ ] `N = M`일 때 탐색 상태 수와 출력 개수를 각각 어떻게 계산하는가?
