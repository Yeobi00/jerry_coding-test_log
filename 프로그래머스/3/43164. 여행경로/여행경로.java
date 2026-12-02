import java.util.*;

class Solution {
    public String[] solution(String[][] tickets) {
        String[] path = new String[tickets.length + 1];
        boolean[] visited = new boolean[tickets.length];
        
        Arrays.sort(tickets, (a, b) -> a[1].compareTo(b[1]));
        
        path[0] = "ICN";
        dfs(0, visited, path, tickets);
        
        return path;
    }
    
    boolean dfs(int count, boolean[] visited, String[] path, String[][] tickets) {
        if (count == visited.length) {
            return true;
        }
        
        for (int i = 0; i < tickets.length; i++) {
            if (visited[i]) continue;
            if (!tickets[i][0].equals(path[count])) continue;
            
            visited[i] = true;
            path[count + 1] = tickets[i][1];
            
            if (dfs(count + 1, visited, path, tickets)) return true;
            
            visited[i] = false;
        }
        
        return false;
    }
}