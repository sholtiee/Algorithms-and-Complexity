// Посчитать доступные роботу клетки и найти максимальное расстояние от старта.
package practice3;

import java.util.Scanner;

// Задача 1.6. Роботы на поле. Поиск в ширину (BFS)
// Сложность O(h * w), память O(h * w)
public class Task1 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Робот на поле:");
        example("""
                5 6
                S...#.
                ##..#.
                ...##.
                .#....
                ......
                """, "reachable=23 maxDistance=11");

        System.out.println("Старт окружён стенами:");
        example("""
                2 2
                S#
                #.
                """, "reachable=1 maxDistance=0");
    }

    static void example(String input, String expected) {
        System.out.println(input.strip());
        String answer = solve(new Scanner(input));
        System.out.println("Ответ: " + answer);
        if (!answer.equals(expected)) throw new AssertionError("Ожидалось: " + expected);
        System.out.println();
    }

    static String solve(Scanner in) {
        int h = in.nextInt();
        int w = in.nextInt();
        char[][] field = new char[h][];
        for (int r = 0; r < h; r++) {
            field[r] = in.next().toCharArray();
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int[][] dist = new int[h][w];
        // В очереди храним одно число r * w + c. Деление на w вернёт строку, остаток — столбец.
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

        // В очереди клетки идут по слоям: первый путь до клетки кратчайший.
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
                // Отмечаем клетку сразу, чтобы другой сосед не добавил её в очередь повторно.
                dist[nr][nc] = dist[r][c] + 1;
                queue.add(nr * w + nc);
            }
        }

        return "reachable=" + reachable + " maxDistance=" + maxDistance;
    }
}
