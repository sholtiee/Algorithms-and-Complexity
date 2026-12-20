package practice4;

import java.util.Arrays;
import java.util.Scanner;

// Задача 3.4. Сеть датчиков. Алгоритм Краскала с DSU
// Сложность O(m log m), память O(n + m)
public class Task3 {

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

        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        DSU dsu = new DSU(n);
        long cost = 0;
        int count = 0;
        for (int[] e : edges) {
            if (e[0] == e[1]) {
                continue;
            }
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                count++;
            }
        }

        System.out.println("cost=" + cost + " edges=" + count);
    }
}
