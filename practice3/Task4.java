// Найти порядок прохождения курсов с учётом зависимостей или вывести CYCLE.
package practice3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

// Задача 4.2. Учебный план. Топологическая сортировка (алгоритм Кана)
// Сложность O(n + m), память O(n + m)
public class Task4 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Порядок курсов:");
        example("""
                5 4
                0 2
                1 2
                2 3
                1 4
                """, "0 1 2 4 3");

        System.out.println("Цикл зависимостей:");
        example("""
                2 2
                0 1
                1 0
                """, "CYCLE");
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

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        // inDegree[v] — сколько курсов ещё нужно пройти перед курсом v.
        int[] inDegree = new int[n];
        for (int i = 0; i < m && in.hasNextInt(); i++) {
            int prerequisite = in.nextInt();
            int course = in.nextInt();
            adj.get(prerequisite).add(course);
            inDegree[course]++;
        }

        IntQueue queue = new IntQueue(n);
        for (int v = 0; v < n; v++) {
            if (inDegree[v] == 0) {
                queue.add(v);
            }
        }

        StringJoiner order = new StringJoiner(" ");
        int size = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            order.add(String.valueOf(v));
            size++;
            for (int to : adj.get(v)) {
                inDegree[to]--;
                if (inDegree[to] == 0) {
                    queue.add(to);
                }
            }
        }

        // Если очередь пуста, а курсы остались, среди их зависимостей есть цикл.
        return size == n ? order.toString() : "CYCLE";
    }
}
