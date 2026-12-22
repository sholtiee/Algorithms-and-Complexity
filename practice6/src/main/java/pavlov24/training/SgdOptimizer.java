// Сделать шаг против градиента, чтобы уменьшить ошибку сети.
package pavlov24.training;

import java.util.Arrays;

/**
 * Применяет обычный SGD update к параметрам модели.
 * Класс не хранит состояние: импульс и другие дополнительные состояния
 * оптимизаторов здесь не используются.
 */
public final class SgdOptimizer {
    /** Запрещает создавать экземпляры класса со статическими операциями обновления. */
    private SgdOptimizer() { }

    /**
     * Обновляет матрицу по правилу {@code parameter -= learningRate * gradient}.
     * Матрица параметров изменяется на месте.
     *
     * @param parameters матрица обучаемых параметров
     * @param gradients матрица градиентов той же формы
     * @param learningRate положительный размер шага оптимизации
     */
    public static void update(double[][] parameters, double[][] gradients, double learningRate) {
        // Решение: каждую строку матрицы весов обновляем тем же методом, что и вектор смещений.
        for (int i = 0; i < parameters.length; i++) {
            update(parameters[i], gradients[i], learningRate);
        }
    }

    /**
     * Одномерный вариант SGD update, используемый для векторов bias.
     * Вектор параметров изменяется на месте.
     *
     * @param parameters обучаемый вектор
     * @param gradients градиент того же размера
     * @param learningRate положительный размер шага оптимизации
     */
    public static void update(double[] parameters, double[] gradients, double learningRate) {
        // Решение: градиент указывает в сторону роста ошибки, поэтому идём в обратную сторону.
        for (int i = 0; i < parameters.length; i++) {
            parameters[i] -= learningRate * gradients[i];
        }
    }

    // Пример: при шаге 0.1 и градиенте 0.5 вес уменьшится на 0.05.
    public static void main(String[] args) {
        double[] weights = {1, 2};
        double[] gradient = {0.5, -0.5};
        double rate = 0.1;
        System.out.println("Веса до шага: " + Arrays.toString(weights));
        System.out.println("Градиент: " + Arrays.toString(gradient) + ", шаг = " + rate);
        update(weights, gradient, rate);
        System.out.println("Веса после шага: " + Arrays.toString(weights));
    }
}
