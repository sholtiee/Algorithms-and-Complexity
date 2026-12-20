package practice4;

import java.util.Scanner;

// Задача 1.6. Роботы на поле. Поиск в ширину (BFS)
// Сложность O(h * w), память O(h * w)
public class Task1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int h = in.nextInt();
        int w = in.nextInt();
        char[][] field = new char[h][];
        for (int r = 0; r < h; r++) {
            field[r] = in.next().toCharArray();
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int[][] dist = new int[h][w];
        IntQueue queue = new IntQueue(h * w);
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                dist[r][c] = -1;
                if (field[r][c] == 'S') {
                    dist[r][c] = 0;
                    queue.add(r * w + c);
                }
            }
        }

        int reachable = 0;
        int maxDistance = 0;
        while (!queue.isEmpty()) {
            int cell = queue.poll();
            int r = cell / w;
            int c = cell % w;
            reachable++;
            maxDistance = Math.max(maxDistance, dist[r][c]);
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr < 0 || nr >= h || nc < 0 || nc >= w) {
                    continue;
                }
                if (field[nr][nc] == '#' || dist[nr][nc] != -1) {
                    continue;
                }
                dist[nr][nc] = dist[r][c] + 1;
                queue.add(nr * w + nc);
            }
        }

        System.out.println("reachable=" + reachable + " maxDistance=" + maxDistance);
    }
}
