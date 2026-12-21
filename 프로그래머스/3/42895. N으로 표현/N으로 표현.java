import java.util.*;

class Solution {
    public int solution(int N, int number) {
        List<Set<Integer>> dp = new ArrayList<>();
        for (int k = 0; k <= 8; k++) {
            dp.add(new HashSet<>());
        }
        
        int repeat = 0;
        
        for (int k = 1; k <= 8; k++) {
            Set<Integer> cur = dp.get(k);
            
            repeat = repeat * 10 + N;
            cur.add(repeat);
            
            for (int i = 1; i < k; i++) {
                for (int a: dp.get(i)) {
                    for (int b: dp.get(k - i)) {
                        cur.add(a + b);
                        cur.add(a - b);
                        cur.add(a * b);
                        if (b != 0) cur.add(a / b);
                    }
                }
            }
            if (cur.contains(number)) return k;
        }
        
        return -1;
    }
}