class Solution {
    public int[] solution(int[] num_list) {
        
        // num_list와 길이가 같은 새로운 배열을 선언
        int[] answer = new int[num_list.length];
        
        // 일반 for문을 사용하여 배열을 뒤집음
        for (int i = 0; i < num_list.length; i++) {
            answer[i] = num_list[num_list.length - 1 - i];
        }
        
        return answer;
    }
}