import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int[] houses = new int[n];
        for (int i = 0; i < houses.length; i++) {
            houses[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(houses);

        int lo = 1, hi = houses[n - 1] - houses[0];
        int answer = 0;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (canPlace(houses, c, mid)) {
                lo = mid + 1;
                answer = mid;
            } else {
                hi = mid - 1;
            }
        }
        System.out.print(answer);
    }

    static boolean canPlace(int[] houses, int c, int d) {
        int count = 1;
        int last = houses[0];

        for (int i = 1; i < houses.length; i++) {
            if (houses[i]- last >= d) {
                count++;
                last = houses[i];
                if (count == c) return true;
            }
        }
        return count >= c;
    }
}