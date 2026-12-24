import java.util.*;

class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> cnts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            cnts.put(c, cnts.getOrDefault(c, 0) + 1);
        }

        int b = cnts.getOrDefault('b' ,0);
        int a = cnts.getOrDefault('a' ,0);
        int l = cnts.getOrDefault('l' ,0) / 2;
        int o = cnts.getOrDefault('o', 0) / 2;
        int n = cnts.getOrDefault('n' ,0);

        int result = Math.min(b,a);
        result = Math.min(result, l);
        result = Math.min(result, o);
        result = Math.min(result, n);

        return result;
    }
}