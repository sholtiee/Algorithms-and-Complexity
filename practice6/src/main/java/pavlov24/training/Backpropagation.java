// Вычислить градиенты весов от выходного слоя к скрытому.
package pavlov24.training;

import java.util.Arrays;

/**
 * Обратный проход для одного примера многоклассовой сети.
 * Получает значения, уже вычисленные прямым проходом, и добавляет их градиенты
 * в {@link BatchGradients}; сам класс не владеет параметрами и не меняет веса.
 */
public final class Backpropagation {
    /** Запрещает создавать экземпляры класса со статическими вычислениями backprop. */
    private Backpropagation() { }

    /**
     * Вычисляет выходную delta, передаёт её в скрытый слой и накапливает градиенты.
     * Все output delta нормируются на размер batch; поэтому накопленные градиенты
     * уже являются средними и дополнительно на batch size не делятся.
     *
     * @param input признаки текущего примера
     * @param hidden активации скрытого слоя этого примера
     * @param probabilities выходные вероятности softmax
     * @param correctClass индекс правильного класса
     * @param outputWeights текущие веса скрытого слоя к выходу; до update они не меняются
     * @param batchSize число примеров, на которое нормируется градиент
     * @param gradients накопитель градиентов всего mini-batch
     */
    public static void accumulateExample(double[] input, double[] hidden, double[] probabilities,
                                         int correctClass, double[][] outputWeights, int batchSize,
                                         BatchGradients gradients) {
        // Решение: сначала считаем градиенты на выходе, затем передаём ошибку в скрытый слой.
        double[] outputDelta = CategoricalCrossEntropy.logitsGradient(probabilities, correctClass, batchSize);
        gradients.accumulateOutputLayer(hidden, outputDelta);
        // Скрытый нейрон влияет на несколько выходов. Складываем их ошибки с весами его связей.
        double[] propagatedDelta = DenseLayerMath.propagateDelta(outputDelta, outputWeights);
        double[] hiddenError = hiddenDelta(propagatedDelta, hidden);
        gradients.accumulateHiddenLayer(input, hiddenError);
    }

    /**
     * Применяет производную sigmoid к ошибке, переданной из следующего слоя.
     *
     * @param propagatedDelta результат передачи ошибки через веса следующего слоя
     * @param hidden активации скрытого слоя; используются для производной sigmoid
     * @return delta каждого скрытого нейрона
     */
    public static double[] hiddenDelta(double[] propagatedDelta, double[] hidden) {
        double[] delta = new double[hidden.length];
        // Решение: производная сигмоиды показывает, насколько выход нейрона чувствителен к изменению входа.
        for (int h = 0; h < hidden.length; h++) {
            delta[h] = propagatedDelta[h] * ActivationFunctions.sigmoidDerivativeFromOutput(hidden[h]);
        }
        return delta;
    }

    // Пример: у двух классов равные шансы. Смотрим, как верная метка 0 влияет на оба слоя.
    public static void main(String[] args) {
        double[] input = {2};
        double[] hidden = {0.5};
        double[][] weights = {{1, -1}};
        double[] probabilities = {0.5, 0.5};
        BatchGradients gradients = new BatchGradients(1, 1, 2);

        accumulateExample(input, hidden, probabilities, 0, weights, 1, gradients);
        System.out.println("Градиент выходного слоя: " + Arrays.deepToString(gradients.outputWeightGradients()));
        System.out.println("Градиент скрытого слоя: " + Arrays.deepToString(gradients.inputWeightGradients()));
    }
}
