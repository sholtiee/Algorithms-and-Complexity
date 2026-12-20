package practice4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Задача 2.2. Авиабилеты. Алгоритм Дейкстры с двоичной кучей
// Сложность O((n + m) log m), память O(n + m)
public class Task2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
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
            adj.get(u).add(new int[]{v, w});
        }

        long inf = Long.MAX_VALUE;
        long[] dist = new long[n];
        for (int i = 0; i < n; i++) {
            dist[i] = inf;
        }
        dist[s] = 0;

        MinHeap heap = new MinHeap();
        heap.add(0, s);
        while (!heap.isEmpty()) {
            long d = heap.peekDist();
            int u = heap.poll();
            if (d > dist[u]) {
                continue;
            }
            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    heap.add(dist[v], v);
                }
            }
        }

        for (int v = 0; v < n; v++) {
            if (v > 0) {
                System.out.print(" ");
            }
            if (dist[v] == inf) {
                System.out.print("INF");
            } else {
                System.out.print(dist[v]);
            }
        }
        System.out.println();
    }
}
