// Отсортировать номера файлов от 0 до 999 999 999 по цифрам.
package practice2;

import java.util.Arrays;

// Поразрядная сортировка (LSD).
// Сложность: O(d * (n + 10)), d не больше 9, то есть O(n); память O(n)
public class Task2 {

    public static void main(String[] args) {
        System.out.println("Идентификаторы: поразрядная сортировка");
        check(new int[]{100000001, 7, 900000000}, new int[]{7, 100000001, 900000000});
        check(new int[]{42, 420, 402}, new int[]{42, 402, 420});
    }

    static void check(int[] arr, int[] expected) {
        System.out.print(Arrays.toString(arr) + " -> ");
        sort(arr);
        if (!Arrays.equals(arr, expected)) throw new AssertionError(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr) + " OK");
    }

    public static void sort(int[] arr) {
        if (arr.length == 0) return;

        int max = arr[0];
        for (int val : arr) {
            if (val < 0 || val > 999999999) return;
            max = Math.max(val, max);
        }

        // Сначала сортируем по единицам, затем по десяткам, сотням и т. д.
        for (int place = 1; max / place > 0; place *= 10) {
            countingSortByDigit(arr, place);
        }
    }

    private static void countingSortByDigit(int[] arr, int place) {
        int[] count = new int[10];
        for (int val : arr) {
            count[(val / place) % 10]++;
        }

        // Накопленные количества задают правую границу группы для каждой цифры.
        for (int digit = 1; digit < 10; digit++) {
            count[digit] += count[digit - 1];
        }

        int[] result = new int[arr.length];
        // При одинаковой цифре сохраняем порядок с предыдущего прохода.
        for (int i = arr.length - 1; i >= 0; i--) {
            int digit = (arr[i] / place) % 10;
            result[--count[digit]] = arr[i];
        }

        System.arraycopy(result, 0, arr, 0, result.length);
    }
}
