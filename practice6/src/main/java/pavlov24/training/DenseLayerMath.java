// Вычислить выходы нейронов и передать ошибку на предыдущий слой.
package pavlov24.training;

import java.util.Arrays;

/**
 * Базовые вычисления полносвязного слоя без хранения его параметров.
 * Во всех матрицах весов первая размерность соответствует входам,
 * вторая — нейронам слоя: {@code weights[input][neuron]}.
 */
public final class DenseLayerMath {
    /** Запрещает создавать экземпляры класса со статическими вычислениями. */
    private DenseLayerMath() { }

    /**
     * Вычисляет аффинное преобразование {@code z = input * weights + bias}.
     *
     * @param input значения нейронов предыдущего слоя
     * @param weights матрица связей размера {@code input.length × bias.length}
     * @param bias смещение каждого нейрона текущего слоя
     * @return предактивации (логиты) текущего слоя
     */
    public static double[] affine(double[] input, double[][] weights, double[] bias) {
        double[] output = new double[bias.length];
        // Решение: к смещению каждого нейрона прибавляем его входы, умноженные на веса связей.
        for (int neuron = 0; neuron < bias.length; neuron++) {
            double sum = bias[neuron];
            for (int i = 0; i < input.length; i++) {
                sum += input[i] * weights[i][neuron];
            }
            output[neuron] = sum;
        }
        return output;
    }

    /**
     * Добавляет внешнее произведение входа и delta в накопитель градиента весов.
     * Операция соответствует формуле {@code dW[i][j] += input[i] * delta[j]}.
     *
     * @param gradient матрица-накопитель размера {@code input.length × delta.length}; изменяется на месте
     * @param input входные значения связи
     * @param delta производные loss по предактивациям нейронов-получателей
     */
    public static void accumulateWeightGradient(double[][] gradient, double[] input, double[] delta) {
        for (int i = 0; i < input.length; i++) {
            for (int neuron = 0; neuron < delta.length; neuron++) {
                // Решение: вклад примера в градиент веса — значение входа, умноженное на delta нейрона.
                gradient[i][neuron] += input[i] * delta[neuron];
            }
        }
    }

    /**
     * Передаёт производную loss на предыдущий слой через матрицу весов.
     * Вычисляет {@code propagated[i] = sum_j(delta[j] * weights[i][j])};
     * производную функции активации вызывающий код применяет отдельно.
     *
     * @param delta производные на текущем (выходном для этой матрицы) слое
     * @param weights матрица размера {@code предыдущийСлой × текущийСлой}
     * @return производные, переданные к каждому входу матрицы
     */
    public static double[] propagateDelta(double[] delta, double[][] weights) {
        double[] propagated = new double[weights.length];
        // Решение: для каждого входа суммируем вклад всех нейронов, с которыми он связан.
        for (int i = 0; i < weights.length; i++) {
            double sum = 0.0;
            for (int neuron = 0; neuron < delta.length; neuron++) {
                sum += delta[neuron] * weights[i][neuron];
            }
            propagated[i] = sum;
        }
        return propagated;
    }

    // Пример: для первого нейрона получаем 1 + 2 × 1 + 3 × 3 = 12.
    public static void main(String[] args) {
        double[] input = {2, 3};
        double[][] weights = {{1, 2}, {3, 4}};
        double[] bias = {1, 0};
        double[] delta = {1, -1};
        double[][] gradient = new double[2][2];

        System.out.println("Вход: " + Arrays.toString(input));
        System.out.println("Выход: " + Arrays.toString(affine(input, weights, bias)));
        accumulateWeightGradient(gradient, input, delta);
        System.out.println("Градиент весов: " + Arrays.deepToString(gradient));
        System.out.println("Ошибка на входе: " + Arrays.toString(propagateDelta(delta, weights)));
    }
}
