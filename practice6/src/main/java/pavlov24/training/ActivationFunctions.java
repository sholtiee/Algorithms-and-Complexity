// Вычислить сигмоиду и её производную.
package pavlov24.training;

/**
 * Статические функции активации, используемые скрытыми слоями нейросети.
 * Класс не хранит параметров модели: методы можно вызывать независимо для каждого нейрона.
 */
public final class ActivationFunctions {
    /** Запрещает создавать экземпляры класса со статическими функциями. */
    private ActivationFunctions() { }

    /**
     * Вычисляет сигмоиду, переводящую вещественный логит в диапазон от 0 до 1.
     * Для положительных и отрицательных аргументов используются разные формы,
     * чтобы уменьшить риск переполнения экспоненты.
     *
     * @param x входная взвешенная сумма нейрона до активации
     * @return значение {@code 1 / (1 + exp(-x))} в интервале (0, 1)
     */
    public static double sigmoid(double x) {
        // Решение: выбираем форму сигмоиды так, чтобы exp не получала большой положительный аргумент.
        if (x >= 0) {
            return 1.0 / (1.0 + Math.exp(-x));
        }
        double e = Math.exp(x);
        return e / (1.0 + e);
    }

    /**
     * Вычисляет производную sigmoid по её входу через сохранённый выход активации.
     * Такая форма позволяет backprop не вычислять экспоненту повторно.
     *
     * @param activation ранее вычисленное значение sigmoid(z)
     * @return производная {@code activation * (1 - activation)}
     */
    public static double sigmoidDerivativeFromOutput(double activation) {
        // Решение: считаем производную по готовому выходу сигмоиды, не вызывая exp повторно.
        return activation * (1.0 - activation);
    }

    // Пример: при x = 0 сигмоида равна 0.5, а её производная — 0.25.
    public static void main(String[] args) {
        for (double x : new double[]{-2, 0, 2}) {
            double y = sigmoid(x);
            System.out.printf("x = %.0f, sigmoid = %.4f, производная = %.4f%n",
                    x, y, sigmoidDerivativeFromOutput(y));
        }
    }
}
