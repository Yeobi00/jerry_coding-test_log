class Solution {
    public int maxPower(String s) {
        int max = 1;
        int cnt = 1;
        for (int i = 1; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == s.charAt(i - 1)) cnt++;
            else cnt = 1;
            
            max = Math.max(max, cnt);
        }

        return max;
    }
}