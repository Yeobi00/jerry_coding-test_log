import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[][] dpMax = new int[n + 1][3];
        int[][] dpMin = new int[n + 1][3];

        for (int i = 1; i <= n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            dpMax[i][0] = Math.max(dpMax[i - 1][0], dpMax[i - 1][1]) + a;
            dpMax[i][1] = Math.max(Math.max(dpMax[i - 1][0], dpMax[i - 1][1]), dpMax[i - 1][2]) + b;
            dpMax[i][2] = Math.max(dpMax[i - 1][1], dpMax[i - 1][2]) + c;

            dpMin[i][0] = Math.min(dpMin[i - 1][0], dpMin[i - 1][1]) + a;
            dpMin[i][1] = Math.min(Math.min(dpMin[i - 1][0], dpMin[i - 1][1]), dpMin[i - 1][2]) + b;
            dpMin[i][2] = Math.min(dpMin[i - 1][1], dpMin[i - 1][2]) + c;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(Math.max(Math.max(dpMax[n][0], dpMax[n][1]), dpMax[n][2]))
                .append(" ")
                .append(Math.min(Math.min(dpMin[n][0], dpMin[n][1]), dpMin[n][2]));
        System.out.print(sb);
    }
}