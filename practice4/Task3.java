// Максимизировать суммарную ценность при весе до W и вывести индексы предметов.
package practice4;

import java.util.Scanner;
import java.util.StringJoiner;

// Рюкзак 0/1. Время и память O(n * (W + 1)).
public class Task3 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Рюкзак: ценность и индексы:");
        example("""
                4 7
                1 1
                3 4
                4 5
                5 7
                """, "9\n1 2");

        System.out.println("Пустой рюкзак:");
        example("1 0\n2 5", "0\n");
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
        int capacity = in.nextInt();
        int[] weight = new int[n];
        // dp[i][w] — лучшая ценность из первых i предметов при вместимости w.
        long[][] dp = new long[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            int mass = in.nextInt();
            long value = in.nextLong();
            weight[i - 1] = mass;
            for (int w = 0; w <= capacity; w++) {
                // Оба варианта берём из предыдущей строки, чтобы не положить предмет дважды.
                dp[i][w] = dp[i - 1][w];
                if (mass <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - mass] + value);
                }
            }
        }

        // Если без предмета ценность меньше, он точно вошёл в ответ.
        boolean[] chosen = new boolean[n];
        int w = capacity;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] > dp[i - 1][w]) {
                chosen[i - 1] = true;
                w -= weight[i - 1];
            }
        }

        StringJoiner indices = new StringJoiner(" ");
        for (int i = 0; i < n; i++) {
            if (chosen[i]) indices.add(String.valueOf(i));
        }
        return dp[n][capacity] + "\n" + indices;
    }
}
