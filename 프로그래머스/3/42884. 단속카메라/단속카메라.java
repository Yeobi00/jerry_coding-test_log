import java.util.*;

class Solution {
    public int solution(int[][] routes) {
        Arrays.sort(routes, (a, b) -> Integer.compare(a[1], b[1]));
        
        int count = 0;
        int last = Integer.MIN_VALUE;
        
        for (int[] route: routes) {
            if (last < route[0]) {
                last = route[1];
                count++;
            }
        }
        return count;
    }
}