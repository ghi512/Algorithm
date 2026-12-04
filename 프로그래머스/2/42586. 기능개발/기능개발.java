import java.util.*;

class Solution {    
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> answer = new ArrayList<>();
        
        for(int i=0; i<progresses.length; i++) {
            int days = (100 - progresses[i]) / speeds[i];
            if((100 - progresses[i]) % speeds[i] > 0) days++;
            q.add(days);
        }
        
        // 7, 3, 9
        
        int prev = q.poll();
        int funs = 1;
        
        while(!q.isEmpty()) {
            int now = q.poll();
            if(now <= prev) {
                funs++;
                continue;
            }
            else {
                answer.add(funs);
                prev = now;
                funs = 1;
            }
        }
        
        answer.add(funs);
        
        int[] ans = new int[answer.size()];
        for(int i=0; i<answer.size(); i++) {
            ans[i] = answer.get(i);
        }
        
        return ans;
    }
}