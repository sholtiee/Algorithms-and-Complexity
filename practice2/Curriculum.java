package practice2;

import java.util.Scanner;

// Задача 4.2: учебный план.
// Пара "prerequisite course" - это ребро prerequisite -> course.
// Порядок изучения - топологическая сортировка, берем алгоритм Кана из Task1.
public class Curriculum {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        // в тесте из условия m = 5, а пар дано 4, поэтому читаем, пока пары есть
        int count = 0;
        int[][] read = new int[m][2];
        while (count < m && in.hasNextInt()) {
            read[count][0] = in.nextInt(); // prerequisite
            read[count][1] = in.nextInt(); // course
            count++;
        }
        int[][] edges = new int[count][];
        for (int i = 0; i < count; i++) {
            edges[i] = read[i];
        }

        int[] order = Task1.sort(n, edges);
        if (order == null) {
            System.out.println("CYCLE");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(order[i]);
        }
        System.out.println(sb);
    }
}
