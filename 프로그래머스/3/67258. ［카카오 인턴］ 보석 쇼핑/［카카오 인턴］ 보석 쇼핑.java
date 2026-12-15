import java.util.*;

class Solution {
    public int[] solution(String[] gems) {        
        
        int total = new HashSet<>(Arrays.asList(gems)).size();
        Map<String, Integer> count = new HashMap<>();
        
        int l = 0;
        int minLen = Integer.MAX_VALUE;
        int[] answer = new int[2];
        
        for (int r = 0; r < gems.length; r++) {
            count.merge(gems[r], 1, Integer::sum);
            
            while (count.size() == total) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    answer[0] = l + 1;
                    answer[1] = r + 1;
                }
                
                count.merge(gems[l], -1, Integer::sum);
                if (count.get(gems[l]) == 0) count.remove(gems[l]);
                l++;
            }
        }
        
        return answer;
    }
}