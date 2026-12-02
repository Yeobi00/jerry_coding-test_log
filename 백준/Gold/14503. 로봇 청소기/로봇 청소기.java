import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int count = 0;

        while (true) {
            if (map[r][c] == 0) {
                map[r][c] = 2;
                count++;
            }

            boolean hasDirty = false;
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (map[nr][nc] == 0) hasDirty = true;
            }

            if (!hasDirty) {
                int nr = r + dr[(d + 2) % 4];
                int nc = c + dc[(d + 2) % 4];

                if (map[nr][nc] != 1) {
                    r = nr;
                    c = nc;
                } else break;
            } else {
                d = (d + 3) % 4;
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (map[nr][nc] == 0) {
                    r = nr;
                    c = nc;
                }
            }
        }

        System.out.print(count);
    }
}