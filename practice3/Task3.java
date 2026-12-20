package practice3;

import java.util.Scanner;

// Задача 3. Рюкзак 0/1 с восстановлением выбранных предметов
// dp[i][w] - максимальная ценность из первых i предметов при вместимости w
// dp[i][w] = max(dp[i - 1][w], dp[i - 1][w - weight] + value)
// Сложность O(n * W), память O(n * W)
public class Task3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int capacity = in.nextInt();
        int[] weight = new int[n];
        int[] value = new int[n];
        for (int i = 0; i < n; i++) {
            weight[i] = in.nextInt();
            value[i] = in.nextInt();
        }

        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (weight[i - 1] <= w) {
                    int take = dp[i - 1][w - weight[i - 1]] + value[i - 1];
                    if (take > dp[i][w]) {
                        dp[i][w] = take;
                    }
                }
            }
        }

        boolean[] chosen = new boolean[n];
        int w = capacity;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen[i - 1] = true;
                w -= weight[i - 1];
            }
        }

        System.out.println(dp[n][capacity]);
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (chosen[i]) {
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(i);
                first = false;
            }
        }
        System.out.println();
    }
}
