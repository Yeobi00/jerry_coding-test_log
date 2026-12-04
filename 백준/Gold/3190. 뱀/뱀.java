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
        ArrayDeque<int[]> turns = new ArrayDeque<>();
        for (int i = 0; i < l; i++) {
            st = new StringTokenizer(br.readLine());
            int t = Integer.parseInt(st.nextToken());
            char c = st.nextToken().charAt(0);
            turns.offer(new int[]{t, c == 'L' ? 0 : 1});
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        boolean[][] body = new boolean[n][n];
        ArrayDeque<int[]> snake = new ArrayDeque<>();
        snake.offer(new int[]{0, 0});
        body[0][0] = true;

        int d = 1;
        int time = 0;

        while (true) {
            time++;

            int[] head = snake.peekFirst();
            int nr = head[0] + dr[d];
            int nc = head[1] + dc[d];

            if (nr < 0 || nr >= n || nc < 0 || nc >= n || body[nr][nc]) break;

            snake.offerFirst(new int[]{nr, nc});
            body[nr][nc] = true;

            if (map[nr][nc] == 1) {
                map[nr][nc] = 0;
            } else {
                int[] tail = snake.pollLast();
                body[tail[0]][tail[1]] = false;
            }

            if (!turns.isEmpty() && turns.peek()[0] == time) {
                int[] t = turns.poll();
                d = t[1] == 0 ? (d + 3) % 4 : (d + 1) % 4;
            }
        }

        System.out.print(time);
    }
}