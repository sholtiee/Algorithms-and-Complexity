// Соединить все датчики с минимальной затратой кабеля. Вывести длину и число рёбер.
package practice3;

import java.util.Arrays;
import java.util.Scanner;

// Задача 3.4. Сеть датчиков. Алгоритм Краскала с DSU
// Сложность O(n + m log(m + 1)), память O(n + m)
public class Task3 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Сеть датчиков с петлёй:");
        example("""
                3 4
                0 0 0
                0 1 5
                1 2 6
                0 2 20
                """, "cost=11 edges=2");

        System.out.println("Два кабеля между датчиками 0 и 1:");
        example("""
                3 4
                0 0 1
                0 1 8
                0 1 2
                1 2 3
                """, "cost=5 edges=2");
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
        int[][] edges = new int[m][3];
        for (int i = 0; i < m; i++) {
            edges[i][0] = in.nextInt();
            edges[i][1] = in.nextInt();
            edges[i][2] = in.nextInt();
        }

        // Каждый раз берём самый дешёвый кабель, который соединяет разные компоненты.
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        DSU dsu = new DSU(n);
        long cost = 0;
        int count = 0;
        for (int[] e : edges) {
            // Петли и рёбра внутри одной компоненты union отклоняет.
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                count++;
            }
        }

        return "cost=" + cost + " edges=" + count;
    }
}
