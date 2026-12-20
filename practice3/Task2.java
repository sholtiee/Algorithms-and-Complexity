// Найти минимальное время перелёта из города s в каждый город. Нет пути — INF.
package practice3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

// Задача 2.2. Авиабилеты. Алгоритм Дейкстры с двоичной кучей
// Сложность O(n + m log(m + 1)), память O(n + m)
public class Task2 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Авиабилеты:");
        example("""
                4 5 0
                0 1 100
                0 2 20
                2 1 30
                1 3 10
                2 3 100
                """, "0 50 20 60");

        System.out.println("Нет рейса до города 2:");
        example("3 1 0\n0 1 7", "0 7 INF");
    }

    static void example(String input, String expected) {
        System.out.println(input.strip());
        String answer = solve(new Scanner(input));
        System.out.println("Ответ: " + answer);
        if (!answer.equals(expected)) throw new AssertionError("Ожидалось: " + expected);
        System.out.println();
    }

    static String solve(Scanner in) {
        int n = in.nextInt();
        int m = in.nextInt();
        int s = in.nextInt();

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            int w = in.nextInt();
            if (w < 0) throw new IllegalArgumentException("Отрицательная длительность рейса");
            adj.get(u).add(new int[]{v, w});
        }

        long inf = Long.MAX_VALUE;
        long[] dist = new long[n];
        Arrays.fill(dist, inf);
        dist[s] = 0;

        MinHeap heap = new MinHeap();
        heap.add(0, s);
        while (!heap.isEmpty()) {
            long d = heap.peekDist();
            int u = heap.poll();
            // Более короткий маршрут уже найден, старую запись пропускаем.
            if (d > dist[u]) continue;
            // До u уже нашли минимум. Проверяем, в какие города быстрее лететь через u.
            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];
                if (d + w < dist[v]) {
                    dist[v] = d + w;
                    heap.add(dist[v], v);
                }
            }
        }

        StringJoiner result = new StringJoiner(" ");
        for (long d : dist) {
            result.add(d == inf ? "INF" : String.valueOf(d));
        }
        return result.toString();
    }
}
