class Solution {
    public String solution(String my_string) {
        String answer = "";

        // 1. 문자열의 글자를 맨 앞(0번)부터 끝까지 하나씩 꺼내기
        for (int i = 0; i < my_string.length(); i++) {
            char ch = my_string.charAt(i); // i번째 글자 1개 꺼내기

            // 2. 꺼낸 글자가 모음(a, e, i, o, u) 중 하나인지 확인
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                // 모음이면 아무것도 하지 않고 건너뛰기
                continue;
            }

            // 3. 모음이 아닌 글자(자음, 공백)만 answer 뒤에 이어 붙이기
            answer += ch;
        }

        return answer;
    }
}