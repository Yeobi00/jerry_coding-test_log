import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b, a)
        );
        
        int n = 0;
        
        for (String operaton: operations) {
            StringTokenizer st = new StringTokenizer(operaton);
            String op = st.nextToken();
            int num = Integer.parseInt(st.nextToken());
            
            if (op.equals("I")) {
                minHeap.offer(num);
                maxHeap.offer(num);
                n++;
            } else {
                if (n <= 0) continue;
                
                if (num == 1) {
                    minHeap.remove(maxHeap.poll());
                } else {
                    maxHeap.remove(minHeap.poll());
                }
                n--;
            }
        }
        
        if (minHeap.isEmpty()) return new int[]{0, 0};
        return new int[]{maxHeap.peek(), minHeap.peek()};
    }
}