package practice2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Задача 4.2. Учебный план
// Алгоритм: топологическая сортировка (алгоритм Кана)
// Пара "prerequisite course" - это ребро prerequisite -> course.
//
// Топологический порядок - такой порядок вершин, где каждое ребро идет слева направо,
// то есть каждый курс стоит после всех своих пререквизитов.
// Если в графе есть цикл (курсы требуют друг друга), такого порядка нет - выводим CYCLE.
// Порядков может быть несколько, задача просит любой допустимый.
//
// Сложность: O(n + m) - каждая вершина один раз проходит через очередь,
// каждое ребро просматривается один раз. Память: O(n + m).
public class Task4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(); // число курсов
        int m = in.nextInt(); // число пар
        // в тесте из условия m = 5, а пар дано 4, поэтому читаем, пока пары есть
        int count = 0;
        int[][] read = new int[m][2];
        while (count < m && in.hasNextInt()) {
            read[count][0] = in.nextInt(); // prerequisite - что надо пройти раньше
            read[count][1] = in.nextInt(); // course - что открывается после
            count++;
        }
        // оставляем только реально прочитанные пары
        int[][] edges = new int[count][];
        for (int i = 0; i < count; i++) {
            edges[i] = read[i];
        }

        int[] order = sort(n, edges);
        if (order == null) {
            System.out.println("CYCLE");
            return;
        }
        // печатаем порядок через пробел
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(order[i]);
        }
        System.out.println(sb);
    }

    // Алгоритм Кана. Возвращает вершины в топологическом порядке или null, если есть цикл.
    public static int[] sort(int n, int[][] edges) {
        // список смежности: adj.get(v) - курсы, которые открываются после v
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // inDegree[v] - сколько у курса v невыполненных пререквизитов (входящих ребер)
        int[] inDegree = new int[n];
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]); // ребро edge[0] -> edge[1]
            inDegree[edge[1]]++;
        }

        // в очередь идут курсы без пререквизитов - их можно проходить сразу.
        // Каждая вершина попадает в очередь максимум один раз, поэтому хватает длины n.
        IntQueue queue = new IntQueue(n);
        for (int v = 0; v < n; v++) {
            if (inDegree[v] == 0) queue.add(v);
        }

        int[] order = new int[n]; // ответ
        int size = 0;             // сколько курсов уже записали
        while (!queue.isEmpty()) {
            int v = queue.poll(); // у v нет невыполненных пререквизитов
            order[size++] = v;    // записываем в ответ, потом size + 1
            for (int to : adj.get(v)) {
                // курс v пройден: у курса to стало на один пререквизит меньше.
                // сначала уменьшаем, потом сравниваем с 0
                if (--inDegree[to] == 0) queue.add(to);
            }
        }

        // не все курсы записаны, значит остался цикл:
        // курсы цикла ждут друг друга, их счетчик никогда не станет 0
        return size == n ? order : null;
    }
}
