package practice2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Задача 2.2: авиабилеты.
// Кратчайшие пути из города s алгоритмом Дейкстры (все длительности неотрицательные).
// Рейс u v w ориентированный: из u в v за время w.
// Сложность: O((n + m) log m) с кучей.
public class Flights {

    static final long INF = Long.MAX_VALUE;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int s = in.nextInt();
        int[][] flights = new int[m][3];
        for (int i = 0; i < m; i++) {
            flights[i][0] = in.nextInt();
            flights[i][1] = in.nextInt();
            flights[i][2] = in.nextInt();
        }

        long[] dist = dijkstra(n, flights, s);
        StringBuilder sb = new StringBuilder();
        for (int v = 0; v < n; v++) {
            if (v > 0) sb.append(' ');
            sb.append(dist[v] == INF ? "INF" : String.valueOf(dist[v]));
        }
        System.out.println(sb);
    }

    public static long[] dijkstra(int n, int[][] flights, int s) {
        // список смежности: adj.get(u) содержит пары {v, w}
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        long[] dist = new long[n];
        for (int i = 0; i < n; i++) dist[i] = INF;
        dist[s] = 0;

        MinHeap heap = new MinHeap();
        heap.add(0, s);
        while (!heap.isEmpty()) {
            long d = heap.peekDist();
            int u = heap.poll();
            // в куче могла остаться старая, более длинная запись про u, пропускаем ее
            if (d > dist[u]) continue;

            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];
                // релаксация: нашли путь в v короче известного
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    heap.add(dist[v], v);
                }
            }
        }
        return dist;
    }
}
