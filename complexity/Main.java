package complexity;

import java.util.Arrays;
import java.util.Random;

public class Main {

    // На каждом уровне сливаем n элементов, уровней log n. Время O(n log n), память O(n).
    public static void mergeSort(int[] a) {
        mergeSort(a, 0, a.length, new int[a.length]);
    }

    private static void mergeSort(int[] a, int left, int right, int[] buffer) {
        if (right - left <= 1) return;
        int middle = left + (right - left) / 2;
        mergeSort(a, left, middle, buffer);
        mergeSort(a, middle, right, buffer);
        int i = left, j = middle, k = left;
        while (i < middle && j < right) {
            if (a[i] <= a[j]) buffer[k++] = a[i++];
            else buffer[k++] = a[j++];
        }
        while (i < middle) buffer[k++] = a[i++];
        while (j < right) buffer[k++] = a[j++];
        System.arraycopy(buffer, left, a, left, right - left);
    }

    static int[] makeArray(int n, int type, Random random) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            if (type == 0) arr[i] = n - i;
            else if (type == 1) arr[i] = i;
            else arr[i] = random.nextInt(n);
        }
        return arr;
    }

    static void test(String name, int type) {
        int[] sizes = {10, 100, 200, 400, 800, 1600, 3200, 6400, 12800, 25600, 51200, 102400};
        Random random = new Random(42);
        System.out.println(name);
        System.out.println("n\tmergeSort (нс)\tArrays.sort (нс)");
        for (int n : sizes) {
            long mergeTime = 0;
            long sortTime = 0;
            for (int k = 0; k < 5; k++) {
                int[] arr = makeArray(n, type, random);
                int[] copy = arr.clone();

                long start = System.nanoTime();
                mergeSort(arr);
                mergeTime += System.nanoTime() - start;

                start = System.nanoTime();
                Arrays.sort(copy);
                sortTime += System.nanoTime() - start;

                if (!Arrays.equals(arr, copy)) throw new AssertionError("Ошибка сортировки");
            }
            System.out.println(n + "\t" + mergeTime / 5 + "\t" + sortTime / 5);
        }
    }

    public static void main(String[] args) {
        int[] example = {5, 1, 4, 1, 3};
        System.out.println("До: " + Arrays.toString(example));
        mergeSort(example);
        System.out.println("После: " + Arrays.toString(example));

        // Прогрев JVM до замеров.
        Random random = new Random(1);
        for (int i = 0; i < 100; i++) {
            int[] arr = makeArray(1000, 2, random);
            mergeSort(arr.clone());
            Arrays.sort(arr);
        }
        test("По убыванию", 0);
        test("По возрастанию", 1);
        test("Случайные числа", 2);
    }
}
