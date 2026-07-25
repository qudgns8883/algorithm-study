class Solution {
    public String solution(String my_string, int n) {
        
        StringBuilder answer = new StringBuilder();
        
        // my_string의 각 문자를 순회합니다.
        for (char ch : my_string.toCharArray()) {
            // 현재 문자를 n번 반복하여 StringBuilder에 추가합니다.
            for (int i = 0; i < n; i++) {
                answer.append(ch);
            }
        }
        
        // StringBuilder를 최종 String으로 변환하여 반환합니다.
        return answer.toString();
    }
}