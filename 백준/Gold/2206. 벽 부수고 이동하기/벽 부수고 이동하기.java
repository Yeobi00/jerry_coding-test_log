import java.io.*;
import java.util.*;

public class Main {
    static int[][] map;
    static int[][][] dist;
    static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        map = new int[n][m];
        dist = new int[n][m][2];

        for (int i = 0; i < n; i++) {
            String s = br.readLine();
            for (int j = 0; j < m; j++) {
                map[i][j] = s.charAt(j) - '0';
            }
        }

        System.out.print(bfs());
    }

    static int bfs() {

        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0, 0});
        dist[0][0][0] = 1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];
            int broken = cur[2];

            if (r == n -1 && c == m - 1) return dist[r][c][broken];

            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;

                int nb;
                if (map[nr][nc] == 0) {
                    nb = broken;
                } else {
                    if (broken == 1) continue;
                    nb = 1;
                }

                if (dist[nr][nc][nb] != 0) continue;

                dist[nr][nc][nb] = dist[r][c][broken] + 1;
                q.offer(new int[]{nr, nc, nb});
            }
        }

        return -1;
    }
}
