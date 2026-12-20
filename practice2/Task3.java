// Сгруппировать пользователей по уровню доступа 0–3, сохранив порядок внутри групп.
package practice2;

import java.util.Arrays;

// Устойчивая сортировка подсчётом.
// Сложность: O(n + 4), то есть O(n); память O(n)
public class Task3 {

    public static void main(String[] args) {
        System.out.println("Уровни доступа: устойчивая сортировка подсчётом");
        check(new int[]{3, 0, 2, 3, 1}, new int[]{1, 4, 2, 0, 3});
        check(new int[]{2, 2, 0, 3}, new int[]{2, 0, 1, 3});
    }

    static void check(int[] levels, int[] expectedOrder) {
        System.out.print(Arrays.toString(levels) + " -> ");
        int[] users = sort(levels);
        if (!Arrays.equals(users, expectedOrder)) throw new AssertionError(Arrays.toString(users));
        System.out.println(Arrays.toString(levels) + " OK");
        System.out.println("Номера пользователей: " + Arrays.toString(users));
    }

    // Сортируем уровни и возвращаем исходные номера пользователей.
    public static int[] sort(int[] levels) {
        int[] count = new int[4];
        for (int level : levels) {
            if (level < 0 || level > 3) throw new IllegalArgumentException("Уровень должен быть от 0 до 3");
            count[level]++;
        }

        // count[i] — позиция сразу после группы i.
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];

        int[] users = new int[levels.length];
        int[] result = new int[levels.length];
        // Заполняем группы справа налево: последний пользователь своего уровня останется последним.
        for (int i = levels.length - 1; i >= 0; i--) {
            int pos = --count[levels[i]];
            users[pos] = i;
            result[pos] = levels[i];
        }
        System.arraycopy(result, 0, levels, 0, levels.length);
        return users;
    }
}
