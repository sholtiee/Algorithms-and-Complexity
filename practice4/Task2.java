// Можно ли набрать ровно target баллов без повторного учёта задач?
package practice4;

import java.util.Scanner;

// Сумма баллов. Время O(n * (target + 1)), память O(target + 1).
public class Task2 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Набрать 11 баллов:");
        example("4 11\n2 5 6 9", "YES");

        System.out.println("Нельзя взять тройку дважды:");
        example("2 6\n3 4", "NO");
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
        int target = in.nextInt();
        // dp[s] — можно ли получить сумму s из уже рассмотренных задач.
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int i = 0; i < n; i++) {
            int value = in.nextInt();
            // Идём с конца: иначе одна задача на 3 балла сначала даст сумму 3, а затем и 6.
            for (int s = target; s >= value; s--) {
                dp[s] = dp[s] || dp[s - value];
            }
        }
        return dp[target] ? "YES" : "NO";
    }
}
