// Вычислить ошибку классификации и её градиент по оценкам классов.
package pavlov24.training;

import java.util.Arrays;

/**
 * Вычисления categorical cross-entropy для многоклассовой классификации.
 * Предполагается, что вероятности получены softmax, а целевая метка задана
 * индексом правильного класса (эквивалент one-hot-вектора).
 */
public final class CategoricalCrossEntropy {
    /** Минимальная вероятность, используемая перед логарифмированием для защиты от log(0). */
    private static final double MIN_PROBABILITY = 1e-15;

    /** Запрещает создавать экземпляры класса со статическими функциями. */
    private CategoricalCrossEntropy() { }

    /**
     * Вычисляет loss одного примера: отрицательный логарифм вероятности правильного класса.
     *
     * @param probabilities вероятности всех классов после softmax
     * @param correctClass индекс класса, соответствующего правильной метке
     * @return значение cross-entropy; чем выше вероятность правильного класса, тем меньше loss
     */
    public static double loss(double[] probabilities, int correctClass) {
        // Решение: чем выше вероятность верного ответа, тем меньше ошибка. Нижняя граница защищает от log(0).
        return -Math.log(Math.max(probabilities[correctClass], MIN_PROBABILITY));
    }

    /**
     * Вычисляет производную среднего batch loss по выходным логитам.
     * Для softmax вместе с cross-entropy она равна {@code (p - oneHot(y)) / batchSize}.
     *
     * @param probabilities вероятности классов для одного примера
     * @param correctClass индекс правильного класса
     * @param batchSize число примеров, на которое нормируется градиент
     * @return новый массив градиентов; входной массив вероятностей не изменяется
     */
    public static double[] logitsGradient(double[] probabilities, int correctClass, int batchSize) {
        // Решение: вычитаем 1 у верного класса и делим весь градиент на размер пакета.
        double[] gradient = probabilities.clone();
        gradient[correctClass] -= 1.0;
        for (int i = 0; i < gradient.length; i++) {
            gradient[i] /= batchSize;
        }
        return gradient;
    }

    // Пример: верный класс имеет индекс 1, поэтому ошибка равна −ln(0.7).
    public static void main(String[] args) {
        double[] p = {0.1, 0.7, 0.2};
        int correct = 1;
        System.out.println("Вероятности: " + Arrays.toString(p));
        System.out.printf("Ошибка для класса %d = %.4f%n", correct, loss(p, correct));
        System.out.println("Градиент: " + Arrays.toString(logitsGradient(p, correct, 1)));
    }
}
