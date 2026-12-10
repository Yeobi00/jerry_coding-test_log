import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        
        TreeMap<Integer, Integer> map = new TreeMap<>();
        
        for (String operaton: operations) {
            StringTokenizer st = new StringTokenizer(operaton);
            String op = st.nextToken();
            int num = Integer.parseInt(st.nextToken());
            
            if (op.equals("I")) {
                map.merge(num, 1, Integer::sum);
                continue;
            }
            
            if (map.isEmpty()) continue;
            
            int key = num == 1 ? map.lastKey() : map.firstKey();
            
            if (map.merge(key, -1, Integer::sum) == 0) {
                map.remove(key);
            }
        }
        
        if (map.isEmpty()) return new int[]{0, 0};
        return new int[]{map.lastKey(), map.firstKey()};
    }
}