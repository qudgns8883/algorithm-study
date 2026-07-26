class Solution {
    public long solution(int a, int b) {
        long answer = 0;
        
        // a와 b 중 작은 값과 큰 값을 구함
        int start = Math.min(a, b);
        int end = Math.max(a, b);
        
        // start부터 end까지 누적해서 더함
        for (int i = start; i <= end; i++) {
            answer += i;
        }
        
        return answer;
    }
}