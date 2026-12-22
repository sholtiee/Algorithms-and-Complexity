// Задать случайные начальные веса с учётом размера слоя.
package pavlov24.training;

import java.util.Random;

/**
 * Заполняет матрицы весов начальными значениями из нормального распределения.
 * Масштаб учитывает число входов и выходов слоя, чтобы начальные значения
 * не были слишком велики для последующих активаций.
 */
public final class WeightInitializer {
    /** Запрещает создавать экземпляры класса со статическими операциями инициализации. */
    private WeightInitializer() { }

    /**
     * Заполняет матрицу случайными значениями {@code Gaussian(0, 1) * sqrt(2/(fanIn+fanOut))}.
     * Переданный генератор позволяет воспроизводить начальные веса при одинаковом seed.
     *
     * @param weights матрица, которую нужно заполнить на месте
     * @param fanIn число нейронов предыдущего слоя
     * @param fanOut число нейронов следующего слоя
     * @param random генератор нормальных случайных чисел
     */
    public static void fillGaussian(double[][] weights, int fanIn, int fanOut, Random random) {
        // Решение: даём нейронам разные начальные веса. Чем больше связей, тем меньше их масштаб.
        double scale = Math.sqrt(2.0 / (fanIn + fanOut));
        for (int i = 0; i < weights.length; i++) {
            for (int j = 0; j < weights[i].length; j++) {
                weights[i][j] = random.nextGaussian() * scale;
            }
        }
    }

    // Пример: фиксируем seed, чтобы при каждом запуске получать одни и те же веса.
    public static void main(String[] args) {
        double[][] weights = new double[2][3];
        fillGaussian(weights, 2, 3, new Random(42));
        System.out.println("Начальные веса для 2 входов и 3 нейронов:");
        for (double[] row : weights) System.out.printf("%.3f  %.3f  %.3f%n", row[0], row[1], row[2]);
    }
}
