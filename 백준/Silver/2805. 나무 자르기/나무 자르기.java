import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long m = Long.parseLong(st.nextToken());

        int[] trees = new int[n];
        int max = 0;

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            trees[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, trees[i]);
        }

        int lo = 0, hi = max;
        int ans = 0;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;

            long total = 0;
            for (int tree: trees) {
                if (tree >= mid) {
                    total += tree - mid;
                    if (total >= m) break;
                }
            }

            if (total >= m) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        System.out.print(ans);
    }
}