# [level 0] 배열의 평균값 - 120817 

[문제 링크](https://school.programmers.co.kr/learn/courses/30/lessons/120817) 

### 성능 요약

메모리: 74.6 MB, 시간: 0.02 ms

### 구분

코딩테스트 연습 > 코딩테스트 입문

### 채점결과

정확성: 100.0<br/>합계: 100.0 / 100.0

### 제출 일자

2026년 07월 25일 13:43:19

### 문제 설명

<p>정수 배열 <code>numbers</code>가 매개변수로 주어집니다. <code>numbers</code>의 원소의 평균값을 return하도록 solution 함수를 완성해주세요.</p>

<hr>

<h5>제한사항</h5>

<ul>
<li>0 ≤ <code>numbers</code>의 원소 ≤ 1,000</li>
<li>1 ≤ <code>numbers</code>의 길이 ≤ 100</li>
<li>정답의 소수 부분이 .0 또는 .5인 경우만 입력으로 주어집니다. </li>
</ul>

<hr>

<h5>입출력 예</h5>
<table class="table">
        <thead><tr>
<th>numbers</th>
<th>result</th>
</tr>
</thead>
        <tbody><tr>
<td>[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]</td>
<td>5.5</td>
</tr>
<tr>
<td>[89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99]</td>
<td>94.0</td>
</tr>
</tbody>
      </table>
<hr>

<h5>입출력 예 설명</h5>

<p>입출력 예 #1</p>

<ul>
<li><code>numbers</code>의 원소들의 평균 값은 5.5입니다.</li>
</ul>

<p>입출력 예 #2</p>

<ul>
<li><code>numbers</code>의 원소들의 평균 값은 94.0입니다.</li>
</ul>


> 출처: 프로그래머스 코딩 테스트 연습, https://school.programmers.co.kr/learn/challenges

---

## 핵심 아이디어

배열의 모든 원소를 더한 합을 배열의 길이로 나누면 평균이 됩니다. 정수 나눗셈으로 인한 소수점 손실을 피하기 위해 합을 저장하는 변수를 `double`로 선언했습니다.

## 접근 방법

for문으로 배열을 순회하며 `sum`에 각 원소를 누적한 뒤, 반복문이 끝나면 `sum / numbers.length`를 반환합니다.

## 시간복잡도

배열을 한 번만 순회하므로 O(n) (n = numbers.length). ([시간복잡도 개념정리](../../../개념정리/시간복잡도.md))

## 사용된 Java 문법/기능

- **for문 기본 순회**: `for (int i = 0; i < numbers.length; i++)` 형태로 인덱스 기반 순회. 배열 원소에 직접 접근할 때 흔히 쓰는 패턴입니다.
- **암묵적 형변환(int -> double)**: `sum`이 `double`로 선언되어 있어 `sum += numbers[i]`에서 int 값이 자동으로 double로 변환되어 더해집니다. 이후 `sum / numbers.length`도 double 나눗셈이 되어 소수점이 정상적으로 계산됩니다. 만약 sum을 int로 선언했다면 정수 나눗셈이 되어 소수점이 버려지는 버그가 생겼을 것입니다.
- (참고) `import java.util.Arrays;`는 실제 코드에서 사용되지 않은 import라 지워도 무방합니다.

## 배운 점

평균을 구할 때는 나눗셈에 사용되는 피연산자 중 하나 이상이 실수(double/float) 타입이어야 소수점이 보존된다는 점을 확인했습니다. `int / int`는 정수 나눗셈이 된다는 점을 항상 주의해야 합니다.
