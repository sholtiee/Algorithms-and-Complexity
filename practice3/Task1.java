package practice3;

import java.util.Scanner;

// Задача 1. Количество путей по карте пещеры вправо и вниз
// dp[r][c] - число путей из левой верхней клетки в клетку (r, c)
// dp[r][c] = dp[r - 1][c] + dp[r][c - 1], для клетки # dp = 0
// Сложность O(rows * cols), память O(rows * cols)
public class Task1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int rows = in.nextInt();
        int cols = in.nextInt();
        char[][] map = new char[rows][];
        for (int r = 0; r < rows; r++) {
            map[r] = in.next().toCharArray();
        }

        long[][] dp = new long[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (map[r][c] == '#') {
                    dp[r][c] = 0;
                } else if (r == 0 && c == 0) {
                    dp[r][c] = 1;
                } else {
                    long fromTop = 0;
                    long fromLeft = 0;
                    if (r > 0) {
                        fromTop = dp[r - 1][c];
                    }
                    if (c > 0) {
                        fromLeft = dp[r][c - 1];
                    }
                    dp[r][c] = fromTop + fromLeft;
                }
            }
        }

        System.out.println(dp[rows - 1][cols - 1]);
    }
}
