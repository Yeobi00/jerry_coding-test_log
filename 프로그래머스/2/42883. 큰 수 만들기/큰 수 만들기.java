import java.util.*;

class Solution {
    public String solution(String number, int k) {
        int n = number.length();
        ArrayDeque<Character> stack = new ArrayDeque<>();
        int count = 0;
        
        for (int i = 0; i < n; i++) {
            char c = number.charAt(i);
            
            while (!stack.isEmpty() && count < k && stack.peekLast() < c) {
                stack.pollLast();
                count++;
            }
            
            stack.addLast(c);
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n - k; i++) {
            sb.append(stack.pollFirst());
        }
        return sb.toString();
    }
}