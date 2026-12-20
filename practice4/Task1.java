// Посчитать пути через пещеру в обход камней, двигаясь только вправо и вниз.
package practice4;

import java.util.Scanner;

// Пещера. Время O(rows * cols), память O(cols).
public class Task1 {

    public static void main(String[] args) throws java.io.IOException {
        if (System.in.available() > 0 || (args.length > 0 && args[0].equals("--stdin"))) {
            System.out.println(solve(new Scanner(System.in)));
            return;
        }

        System.out.println("Пещера:");
        example("""
                3 3
                ...
                ##.
                ...
                """, "1");

        System.out.println("Все пути перекрыты:");
        example("""
                2 2
                .#
                #.
                """, "0");
    }

    static void example(String input, String expected) {
        System.out.println(input.strip());
        String answer = String.valueOf(solve(new Scanner(input)));
        System.out.println("Ответ: " + answer);
        if (!answer.equals(expected)) throw new AssertionError("Ожидалось: " + expected);
        System.out.println();
    }

    static long solve(Scanner in) {
        int rows = in.nextInt();
        int cols = in.nextInt();
        long[] dp = new long[cols];
        // В стартовой клетке считаем один путь без шагов.
        dp[0] = 1;

        for (int r = 0; r < rows; r++) {
            String row = in.next();
            for (int c = 0; c < cols; c++) {
                // До обновления dp[c] хранит пути сверху, а dp[c - 1] уже слева.
                if (row.charAt(c) == '#') dp[c] = 0;
                else if (c > 0) dp[c] += dp[c - 1];
            }
        }
        return dp[cols - 1];
    }
}
