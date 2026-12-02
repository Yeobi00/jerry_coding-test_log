import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        
        int n = words.length;
        int[] dist = new int[n];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        
        for (int i = 0; i < n; i++) {
            if (canChange(begin, words[i])) {
                q.offer(i);
                dist[i] = 1;
            }
        }
        
        while (!q.isEmpty()) {
            int cur = q.poll();
            if (words[cur].equals(target)) return dist[cur];
            
            for (int i = 0; i < n; i++) {
                if (dist[i] != 0) continue;
                if (!canChange(words[cur], words[i])) continue;
                
                q.offer(i);
                dist[i] = dist[cur] + 1;
            }
        }
        
        return 0;
    }
    
    boolean canChange(String a, String b) {
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) count++;
        }
        return count == 1;
    }
}