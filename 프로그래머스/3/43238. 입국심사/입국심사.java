import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long max = 0;
        for (int t: times) max = Math.max(max, t);
        
        long lo = 0, hi = max * n;
        long ans = hi;
        
        while (lo <= hi) {
            long mid = (lo + hi) / 2;
            if (canTest(n, mid, times)) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return ans;
    }
    
    public boolean canTest(int n, long time, int[] times) {
        long total = 0;
        for (int t: times) {
            total += time / t;
            if (total >= n) return true;
        }
        return total >= n;
    }
}