package practice4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Задача 4.2. Учебный план. Топологическая сортировка (алгоритм Кана)
// Сложность O(n + m), память O(n + m)
public class Task4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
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

        int[] order = new int[n];
        int size = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            order[size] = v;
            size++;
            for (int to : adj.get(v)) {
                inDegree[to]--;
                if (inDegree[to] == 0) {
                    queue.add(to);
                }
            }
        }

        if (size < n) {
            System.out.println("CYCLE");
            return;
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(order[i]);
        }
        System.out.println();
    }
}
