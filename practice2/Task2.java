package practice2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Задача 2.2. Авиабилеты
// Алгоритм: Дейкстра (кратчайшие пути) с собственной кучей MinHeap
// Ищем кратчайшее время из города s во все города, длительности неотрицательные.
// Рейс u v w ориентированный: из u в v за время w.
//
// Почему не BFS: у рейсов разная длительность, BFS считал бы число пересадок, а не время.
// Почему только неотрицательные веса: Дейкстра считает расстояние до вынутого
// из кучи города окончательным. С отрицательным ребром это было бы неверно.
//
// Сложность: O((n + m) log m) - каждый рейс может добавить запись в кучу,
// а каждая операция с кучей стоит log. Память: O(n + m).
public class Task2 {

    // "бесконечность" - до города пока нет пути
    static final long INF = Long.MAX_VALUE;

    public static void main(String[] args) {
        // чтение входа: n m s, потом m рейсов u v w
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int s = in.nextInt();
        int[][] flights = new int[m][3];
        for (int i = 0; i < m; i++) {
            flights[i][0] = in.nextInt(); // откуда
            flights[i][1] = in.nextInt(); // куда
            flights[i][2] = in.nextInt(); // длительность
        }

        long[] dist = dijkstra(n, flights, s);

        // вывод через пробел, недостижимые города печатаем как INF
        StringBuilder sb = new StringBuilder();
        for (int v = 0; v < n; v++) {
            if (v > 0) sb.append(' ');
            sb.append(dist[v] == INF ? "INF" : String.valueOf(dist[v]));
        }
        System.out.println(sb);
    }

    public static long[] dijkstra(int n, int[][] flights, int s) {
        // Список смежности: adj.get(u) - список пар {v, w}, куда можно улететь из u и за сколько.
        // Список, а не матрица, потому что хранит только реальные рейсы: O(n + m) памяти.
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        // dist[v] - лучшее известное время до v. long, чтобы сумма не переполнилась.
        long[] dist = new long[n];
        for (int i = 0; i < n; i++) dist[i] = INF;
        dist[s] = 0; // до стартового города 0

        // куча выдает город с наименьшим расстоянием
        MinHeap heap = new MinHeap();
        heap.add(0, s);
        while (!heap.isEmpty()) {
            long d = heap.peekDist(); // расстояние, с которым город лежал в куче
            int u = heap.poll();      // город с минимальным расстоянием

            // Ленивое удаление: куча не умеет менять приоритет, поэтому при улучшении
            // мы просто кладем новую запись. Старая (с большим d) потом всплывет - пропускаем ее.
            if (d > dist[u]) continue;

            // релаксация всех рейсов из u
            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];
                // если лететь в v через u быстрее, чем известно сейчас, - обновляем
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    heap.add(dist[v], v);
                }
            }
        }
        return dist;
    }
}
