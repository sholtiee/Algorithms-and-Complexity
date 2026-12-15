package practice2;

import java.util.Scanner;

// Задача 1.6: роботы на поле.
// Поиск в ширину (BFS) по клеткам поля, ходить можно вверх, вниз, влево, вправо.
// Сложность: O(h * w), каждая клетка попадает в очередь не больше одного раза.
public class Robots {

    // смещения для четырех направлений: вверх, вниз, влево, вправо
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int h = in.nextInt();
        int w = in.nextInt();
        char[][] field = new char[h][];
        for (int r = 0; r < h; r++) {
            field[r] = in.next().toCharArray();
        }

        int[] result = solve(field, h, w);
        System.out.println("reachable=" + result[0] + " maxDistance=" + result[1]);
    }

    // Возвращает {количество достижимых клеток, максимальное расстояние от S}
    public static int[] solve(char[][] field, int h, int w) {
        // расстояние до каждой клетки, -1 значит "еще не были"
        int[][] dist = new int[h][w];
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                dist[r][c] = -1;
            }
        }

        // клетку (r, c) кладем в очередь одним числом r * w + c
        IntQueue queue = new IntQueue(h * w);
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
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
                int nr = r + DR[k];
                int nc = c + DC[k];
                // не выходим за поле, не идем в стену, не заходим повторно
                if (nr < 0 || nr >= h || nc < 0 || nc >= w) continue;
                if (field[nr][nc] == '#' || dist[nr][nc] != -1) continue;
                dist[nr][nc] = dist[r][c] + 1;
                queue.add(nr * w + nc);
            }
        }
        return new int[]{reachable, maxDistance};
    }
}
