package practice2;

import java.util.Arrays;
import java.util.Scanner;

// Задача 3.4. Сеть датчиков
// Алгоритм: Краскал (минимальное остовное дерево) + DSU
// Сортируем ребра по возрастанию веса,
// берем ребро, если оно соединяет две разные компоненты (проверка через DSU).
// Петли u u ничего не соединяют, поэтому пропускаются.
//
// Идея: жадно берем самые дешевые кабели. Если концы ребра уже в одной группе,
// ребро создало бы цикл - это лишний кабель, его не берем.
// Почему DSU: нужно быстро отвечать "в одной ли группе u и v?" - почти за O(1).
//
// Сложность: O(m log m) - это сортировка, DSU работает почти мгновенно.
public class Task3 {

    public static void main(String[] args) {
        // чтение входа: n m, потом m ребер u v w
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[][] edges = new int[m][3];
        for (int i = 0; i < m; i++) {
            edges[i][0] = in.nextInt(); // первый датчик
            edges[i][1] = in.nextInt(); // второй датчик
            edges[i][2] = in.nextInt(); // стоимость кабеля
        }

        long[] result = kruskal(n, edges);
        System.out.println("cost=" + result[0] + " edges=" + result[1]);
    }

    // Возвращает {суммарную стоимость, число выбранных ребер}
    public static long[] kruskal(int n, int[][] edges) {
        // 1. сортируем ребра по весу (третий элемент) от дешевых к дорогим
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        // 2. вначале каждый датчик - отдельная группа
        DSU dsu = new DSU(n);
        long cost = 0;
        int count = 0;

        // 3. идем по ребрам от дешевых к дорогим
        for (int[] e : edges) {
            // петля u u соединяет датчик сам с собой - две компоненты она не соединяет
            if (e[0] == e[1]) continue;
            // union вернет true, только если u и v были в РАЗНЫХ группах -
            // тогда ребро нужно, берем его. Иначе это был бы цикл.
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                count++;
            }
        }
        // в связном графе выйдет n - 1 ребро
        return new long[]{cost, count};
    }
}
