import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        int n = genres.length;
        
        Map<String, List<Integer>> songs = new HashMap<>();
        Map<String, Integer> total = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            songs.computeIfAbsent(genres[i], k -> new ArrayList<>()).add(i);
            total.put(genres[i], total.getOrDefault(genres[i], 0) + plays[i]);
        }
        
        List<String> order = new ArrayList<>(total.keySet());
        order.sort((a, b) -> total.get(b) - total.get(a));
        
        List<Integer> answer = new ArrayList<>();
        for (String g: order) {
            List<Integer> list = songs.get(g);
            Collections.sort(list, (a, b) -> plays[b] - plays[a]);
            
            for (int i = 0; i < Math.min(2, list.size()); i++) {
                answer.add(list.get(i));
            }
        }
        
        int[] result = new int[answer.size()];
        for (int i = 0; i < answer.size(); i++) {
            result[i] = answer.get(i);
        }
        return result;
    }
}