import java.io.*;
import java.util.*;

public class Main {
    static int max = 0;
    static int n;
    static int m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        int[][] map = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        dfs(map, 0, 0, 0);
        System.out.print(max);
    }

    static void dfs(int[][] map, int startR, int startC, int wall) {
        if (wall == 3) {
            int[][] copy = new int[n][];
            for (int i = 0; i < n; i++) {
                copy[i] = Arrays.copyOf(map[i], m);
            }

            ArrayDeque<int[]> q = new ArrayDeque<>();

            int[] dr = {1, -1, 0, 0};
            int[] dc = {0, 0, 1, -1};

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (copy[i][j] == 2) q.offer(new int[]{i, j});
                }
            }

            while (!q.isEmpty()) {
                int[] cur = q.poll();
                int r = cur[0], c = cur[1];

                for (int i = 0; i < 4; i++) {
                    int nr = r + dr[i];
                    int nc = c + dc[i];

                    if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                    if (copy[nr][nc] != 0) continue;

                    copy[nr][nc] = 2;
                    q.offer(new int[]{nr, nc});
                }
            }

            int cnt = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (copy[i][j] == 0) {
                        cnt++;
                    }
                }
            }

            max = Math.max(max, cnt);
            return;
        }

        for (int i = startR; i < n; i++) {
            for (int j = (i == startR ? startC : 0); j < m; j++) {
                if (map[i][j] == 0) {
                    map[i][j] = 1;
                    dfs(map, i, j + 1, wall + 1);
                    map[i][j] = 0;
                }
            }
        }
    }
}