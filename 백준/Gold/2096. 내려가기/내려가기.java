import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int max0 = 0, max1 = 0, max2 = 0;
        int min0 = 0, min1 = 0, min2 = 0;

        for (int i = 1; i <= n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            int nMax0 = Math.max(max0, max1) + a;
            int nMax1 = Math.max(Math.max(max0, max1), max2) + b;
            int nMax2 = Math.max(max1, max2) + c;

            int nMin0 = Math.min(min0, min1) + a;
            int nMin1 = Math.min(Math.min(min0, min1), min2) + b;
            int nMin2 = Math.min(min1, min2) + c;

            max0 = nMax0; max1 = nMax1; max2 = nMax2;
            min0 = nMin0; min1 = nMin1; min2 = nMin2;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(Math.max(Math.max(max0, max1), max2))
                .append(" ")
                .append(Math.min(Math.min(min0, min1), min2));
        System.out.print(sb);
    }
}