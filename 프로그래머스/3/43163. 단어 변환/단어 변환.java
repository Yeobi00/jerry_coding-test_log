class Solution {
    int min = Integer.MAX_VALUE;
    
    public int solution(String begin, String target, String[] words) {
        boolean[] visited = new boolean[words.length];
        dfs(begin, visited, target, words, 0);
        
        if (min == Integer.MAX_VALUE) min = 0;
        return min;
    }
    
    void dfs(String now, boolean[] visited, String target, String[] words, int count) {
        if (now.equals(target)) {
            min = Math.min(min, count);
            return;
        }
        
        for (int i = 0; i < words.length; i++) {
            if (visited[i]) continue;
            if (canChange(now, words[i])) {
                visited[i] = true;
                dfs(words[i], visited, target, words, count + 1);
                visited[i] = false;
            }
        }
        
        return;
    }
    
    boolean canChange(String a, String b) {
        if (a.length() != b.length()) return false;
        
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            char c1 = a.charAt(i);
            char c2 = b.charAt(i);
            if (c1 != c2) count++;
        }
        
        if (count != 1) return false;
        return true;
    }
}