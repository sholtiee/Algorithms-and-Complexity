package practice2;

import java.util.Arrays;
import java.util.Scanner;

// Задача 3.4: сеть датчиков.
// Минимальный остов алгоритмом Краскала: ребра по возрастанию веса,
// берем ребро, если оно соединяет две разные компоненты (проверка через DSU).
// Петли u u ничего не соединяют, поэтому пропускаются.
// Сложность: O(m log m) на сортировку.
public class Sensors {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[][] edges = new int[m][3];
        for (int i = 0; i < m; i++) {
            edges[i][0] = in.nextInt();
            edges[i][1] = in.nextInt();
            edges[i][2] = in.nextInt();
        }

        long[] result = kruskal(n, edges);
        System.out.println("cost=" + result[0] + " edges=" + result[1]);
    }

    // Возвращает {суммарную стоимость, число выбранных ребер}
    public static long[] kruskal(int n, int[][] edges) {
        // сортируем ребра по весу (третий элемент)
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        DSU dsu = new DSU(n);
        long cost = 0;
        int count = 0;
        for (int[] e : edges) {
            if (e[0] == e[1]) continue; // петля не соединяет две компоненты
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                count++;
            }
        }
        return new long[]{cost, count};
    }
}
