import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[][] dp = new int[n + 1][3];
        dp[1][1] = Integer.parseInt(br.readLine());

        for (int i = 2; i <= n; i++) {
            int c = Integer.parseInt(br.readLine());

            dp[i][1] = Math.max(dp[i - 2][1], dp[i - 2][2]) + c;
            dp[i][2] = dp[i - 1][1] + c;
        }

        System.out.print(Math.max(dp[n][1], dp[n][2]));
    }
}