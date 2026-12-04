import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] map = new int[n][n];

        int k = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            map[r - 1][c - 1] = 1;
        }

        int l = Integer.parseInt(br.readLine());
        ArrayDeque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < l; i++) {
            st = new StringTokenizer(br.readLine());
            int t = Integer.parseInt(st.nextToken());
            String c = st.nextToken();
            int j;
            if (c.equals("L")) j = 0;
            else j = 1;
            q.offer(new int[]{t, j});
        }

        boolean[][] mine = new boolean[n][n];
        int rTail = 0, cTail = 0, rHead = 0, cHead = 0;
        int d = 1;
        mine[0][0] = true;
        int time = 0;

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int[][] dirAt = new int[n][n];

        while (true) {
            time++;

            dirAt[rHead][cHead] = d;
            int nr = rHead + dr[d];
            int nc = cHead + dc[d];

            if (nr < 0 || nr >= n || nc < 0 || nc >= n) break;
            if (mine[nr][nc]) break;

            rHead = nr;
            cHead = nc;

            if (map[nr][nc] == 1) map[nr][nc] = 0;
            else {
                mine[rTail][cTail] = false;
                int td = dirAt[rTail][cTail];
                rTail += dr[td];
                cTail += dc[td];
            }
            mine[rHead][cHead] = true;

            if (!q.isEmpty() && q.peek()[0] == time) {
                int[] trans = q.poll();
                d = trans[1] == 0 ? (d + 3) % 4 : (d + 1) % 4;
            }
        }

        System.out.print(time);
    }
}