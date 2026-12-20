package practice3;

import java.util.Scanner;

// Задача 2. Можно ли набрать ровно target баллов (сумма подмножества)
// dp[s] - можно ли получить сумму s из уже рассмотренных задач
// dp[s] = dp[s] или dp[s - value], s перебирается с конца, чтобы задача бралась один раз
// Сложность O(n * target), память O(target)
public class Task2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int target = in.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = in.nextInt();
        }

        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int i = 0; i < n; i++) {
            for (int s = target; s >= values[i]; s--) {
                if (dp[s - values[i]]) {
                    dp[s] = true;
                }
            }
        }

        if (dp[target]) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
