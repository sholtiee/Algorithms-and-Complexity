// Отсортировать координаты пикселей из [0, 1) по возрастанию.
package practice2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Карманная сортировка.
// При равномерном распределении в среднем O(n), в худшем O(n^2), память O(n)
public class Task1 {

    public static void main(String[] args) {
        System.out.println("Координаты: карманная сортировка");
        check(new double[]{0.25, 0.10, 0.80, 0.45}, new double[]{0.10, 0.25, 0.45, 0.80});
        check(new double[]{0.77, 0.07, 0.70}, new double[]{0.07, 0.70, 0.77});
    }

    static void check(double[] arr, double[] expected) {
        System.out.print(Arrays.toString(arr) + " -> ");
        sort(arr);
        if (!Arrays.equals(arr, expected)) throw new AssertionError(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr) + " OK");
    }

    public static void sort(double[] arr) {
        if (arr.length == 0) return;
        int s = arr.length;
        List<List<Double>> buckets = new ArrayList<>(s);

        for (int i = 0; i < s; i++) {
            buckets.add(new ArrayList<>());
        }

        for (double val : arr) {
            if (!(val >= 0 && val < 1.0)) {
                return;
            }
            // Например, при 4 карманах координата 0.8 попадает в карман 3.
            int index = (int) (val * s);
            buckets.get(index).add(val);
        }

        // Диапазоны карманов не пересекаются, поэтому достаточно сортировать каждый отдельно.
        int index = 0;
        for (List<Double> bucket : buckets) {
            insertionSort(bucket);
            for (double val : bucket) {
                arr[index++] = val;
            }
        }
    }

    private static void insertionSort(List<Double> bucket) {
        for (int i = 1; i < bucket.size(); i++) {
            double key = bucket.get(i);
            int j = i - 1;
            while (j >= 0 && bucket.get(j) > key) {
                bucket.set(j + 1, bucket.get(j));
                j--;
            }
            bucket.set(j + 1, key);
        }
    }
}
