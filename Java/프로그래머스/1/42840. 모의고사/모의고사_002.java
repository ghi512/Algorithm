import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        int[][] pattern = {
            {1, 2, 3, 4, 5},
            {2, 1, 2, 3, 2, 4, 2, 5},
            {3, 3, 1, 1, 2, 2, 4, 4, 5, 5}
        };
        
        int[] score = new int[3];
        
        for(int i=0; i<answers.length; i++) {
            for(int p=0; p<pattern.length; p++) {
                if(answers[i] == pattern[p][i % pattern[p].length]) {
                    score[p]++;
                }
            }
        }
        
        int max = Arrays.stream(score).max().getAsInt();
        
        ArrayList<Integer> answer = new ArrayList<>();
        for(int i=0; i<score.length; i++) {
            if(score[i] == max) {
                answer.add(i+1);
            }
        }
        
        return answer.stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
    }
}