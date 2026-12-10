import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> q = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(br.readLine());
            q.offer(num);
        }

        int sum = 0;
        while (q.size() >= 2) {
            int num1 = q.poll();
            int num2 = q.poll();
            sum += num1 + num2;
            q.offer(num1 + num2);
        }

        System.out.print(sum);
    }
}