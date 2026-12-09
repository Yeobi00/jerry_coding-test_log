import java.util.*;

class Solution {
    Map<String, List<Integer>> map = new HashMap<>();
    
    public int[] solution(String[] info, String[] query) {
        int[] result = new int[query.length];
        
        for (String i: info) {
            StringTokenizer st = new StringTokenizer(i);
            String lang = st.nextToken();
            String part = st.nextToken();
            String level = st.nextToken();
            String menu = st.nextToken();
            int score = Integer.parseInt(st.nextToken());
            addKeys(0, "", score, new String[]{lang, part, level, menu});
        }
        
        for (List<Integer> list: map.values()) {
            Collections.sort(list);
        }
        
        for (int i = 0; i < query.length; i++) {
            String q = query[i];
            String[] words = q.split(" and ");
            StringTokenizer st = new StringTokenizer(words[3]);
            String menu = st.nextToken();
            int score = Integer.parseInt(st.nextToken());
            
            StringBuilder sb = new StringBuilder();
            sb.append(words[0]).append(words[1]).append(words[2]).append(menu);
            
            List<Integer> arr = map.getOrDefault(sb.toString(), new ArrayList<>());
            
            int l = 0, r = arr.size();
            while (l < r) {
                int mid = (l + r) / 2;
                if (arr.get(mid) >= score) r = mid;
                else l = mid + 1;
            }
            result[i] = arr.size() - l;
        }
        
        return result;
    }
    
    public void addKeys(int depth, String cur, int score, String[] keys) {
        if (depth == 4) {
            map.computeIfAbsent(cur, k -> new ArrayList<>()).add(score);
            return;
        }
        
        addKeys(depth + 1, cur.concat(keys[depth]), score, keys);
        addKeys(depth + 1, cur.concat("-"), score, keys);
    }
}