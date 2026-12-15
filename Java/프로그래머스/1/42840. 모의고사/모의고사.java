import java.util.*;

class Solution {
    private static final int[][] RULES = {
        {1, 2, 3, 4, 5},
        {2, 1, 2, 3, 2, 4, 2, 5},
        {3, 3, 1, 1, 2, 2, 4, 4, 5, 5}
    };
    
    public int[] solution(int[] answers) {
        int[] corrects = new int[3];
        int max = 0;
        
        for(int i=0; i<answers.length; i++) {
            int answer = answers[i];
            
            for(int student=0; student<3; student++) {
                int[] rule = RULES[student];
                int picked = rule[i % rule.length];
                
                if(answer == picked) {
                    corrects[student]++;
                    if(corrects[student] > max) {
                        max = corrects[student];
                    }
                }
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0; i<3; i++) {
            if(corrects[i] == max) {
                result.add(i+1);
            }
        }
        
        return result.stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
    }
}