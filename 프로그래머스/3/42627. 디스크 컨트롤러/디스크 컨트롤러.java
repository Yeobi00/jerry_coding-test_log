import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        int n = jobs.length;
        
        int[][] arr = new int[n][];
        for (int i = 0; i < n; i++) {
            arr[i] = new int[]{i, jobs[i][0], jobs[i][1]};
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        
        PriorityQueue<int[]> waiting = new PriorityQueue<>((a, b) -> {
            if (a[2] != b[2]) return Integer.compare(a[2], b[2]);
            if (a[1] != b[1]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]);
        });
        
        int t = 0;
        int idx = 0;
        int done = 0;
        int total = 0;
        
        while (done < n) {
            while (idx < n && arr[idx][1] <= t) {
                waiting.offer(arr[idx++]);
            }
            
            if (waiting.isEmpty()) {
                t = arr[idx][1];
                continue;
            }
            
            int[] task = waiting.poll();
            t += task[2];
            total += t - task[1];
            done++;
        }
        
        return total / n;
    }
}