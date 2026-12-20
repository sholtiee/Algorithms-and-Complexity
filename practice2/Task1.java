package practice2;

import java.util.Scanner;

// Задача 1.6. Роботы на поле
// Алгоритм: поиск в ширину (BFS)
// Обходим клетки поля волной от S, ходить можно вверх, вниз, влево, вправо.
//
// Почему BFS: каждый шаг стоит одинаково (1), а BFS обходит клетки слоями -
// сначала все на расстоянии 1, потом 2 и т.д. Поэтому расстояние,
// которое первым записали в клетку, всегда минимальное.
//
// Сложность: O(h * w) - каждая клетка попадает в очередь не больше одного раза
// и у нее проверяются только 4 соседа. Память: O(h * w) на dist и очередь.
public class Task1 {

    // Смещения для четырех направлений: вверх, вниз, влево, вправо.
    // k-е направление: строка меняется на DR[k], столбец на DC[k].
    // Так вместо четырех одинаковых if получается один цикл.
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public static void main(String[] args) {
        // чтение входа: h w, потом h строк поля
        Scanner in = new Scanner(System.in);
        int h = in.nextInt();
        int w = in.nextInt();
        char[][] field = new char[h][];
        for (int r = 0; r < h; r++) {
            field[r] = in.next().toCharArray(); // строка "S...#." -> массив символов
        }

        int[] result = solve(field, h, w);
        System.out.println("reachable=" + result[0] + " maxDistance=" + result[1]);
    }

    // Возвращает {количество достижимых клеток, максимальное расстояние от S}
    public static int[] solve(char[][] field, int h, int w) {
        // dist[r][c] - кратчайшее число шагов от S до клетки (r, c).
        // -1 значит "еще не были". Один массив заменяет сразу два:
        // и отметку посещения, и расстояние.
        int[][] dist = new int[h][w];
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                dist[r][c] = -1;
            }
        }

        // Очередь хранит int, поэтому клетку (r, c) кодируем одним числом r * w + c.
        // Обратно: r = cell / w, c = cell % w.
        // Размера h * w хватает, потому что каждая клетка кладется максимум один раз.
        IntQueue queue = new IntQueue(h * w);

        // ищем старт S: расстояние 0, кладем в очередь
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (field[r][c] == 'S') {
                    dist[r][c] = 0;
                    queue.add(r * w + c);
                }
            }
        }

        int reachable = 0;   // сколько клеток достали из очереди = сколько достижимо
        int maxDistance = 0; // самое большое расстояние среди достижимых
        while (!queue.isEmpty()) {
            // достаем клетку из начала очереди и раскодируем координаты
            int cell = queue.poll();
            int r = cell / w;
            int c = cell % w;

            // каждая клетка выходит из очереди ровно один раз, тут ее и считаем
            reachable++;
            maxDistance = Math.max(maxDistance, dist[r][c]);

            // смотрим 4 соседей
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k];
                int nc = c + DC[k];
                // за границу поля выходить нельзя
                if (nr < 0 || nr >= h || nc < 0 || nc >= w) continue;
                // в стену нельзя, в уже посещенную клетку второй раз не идем
                if (field[nr][nc] == '#' || dist[nr][nc] != -1) continue;
                // сосед на 1 шаг дальше текущей клетки
                dist[nr][nc] = dist[r][c] + 1;
                queue.add(nr * w + nc);
            }
        }
        return new int[]{reachable, maxDistance};
    }
}
