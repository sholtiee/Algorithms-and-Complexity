// Обучить сеть на стрелках и проверить точность на новых примерах.
package pavlov24.training;

import pavlov24.data.ArrowDirection;
import pavlov24.data.ArrowSample;
import pavlov24.data.ArrowDataset;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Фасад распознавателя, который соединяет нейросеть, обучение по эпохам и оценку.
 * Swing-интерфейс использует этот класс, не обращаясь напрямую к внутренним вычислениям сети.
 */
public final class ArrowRecognizer {
    /** Модель, хранящая веса и выполняющая прямой проход и обновление batch. */
    private final DenseNeuralNetwork network;
    /** Компонент, который перемешивает обучающие примеры и организует эпохи. */
    private final EpochTrainer trainer;
    /** Компонент оценки, не меняющий параметры сети. */
    private final ClassifierEvaluator evaluator;

    /**
     * Создаёт сеть распознавания 256 входов → 32 скрытых нейрона → 4 направления.
     * Тот же seed обеспечивает воспроизводимые начальные веса и перемешивание.
     *
     * @param seed seed инициализации весов; для перемешивания используется {@code seed + 1}
     */
    public ArrowRecognizer(long seed) {
        network = new DenseNeuralNetwork(ArrowSample.PIXEL_COUNT, 32,
                ArrowDirection.values().length, seed);
        trainer = new EpochTrainer(network, seed + 1);
        evaluator = new ClassifierEvaluator(network);
    }

    /**
     * Обучает модель одну эпоху на переданном обучающем наборе.
     *
     * @param dataset набор примеров для обучения
     * @param batchSize число примеров в mini-batch
     * @param learningRate шаг SGD для всех параметров
     * @return средний loss по эпохе
     */
    public double trainEpoch(ArrowDataset dataset, int batchSize, double learningRate) {
        return trainer.trainEpoch(dataset, batchSize, learningRate);
    }

    /**
     * Получает распределение вероятностей классов для одного рисунка без обучения.
     *
     * @param pixels вектор пикселей длиной 256
     * @return вероятности в порядке, заданном {@link ArrowDirection}
     */
    public double[] probabilities(double[] pixels) {
        return network.predict(pixels);
    }

    /**
     * Возвращает класс с наибольшей предсказанной вероятностью.
     * При равных значениях выбирается класс с меньшим индексом.
     *
     * @param pixels вектор пикселей длиной 256
     * @return предсказанное направление стрелки
     */
    public ArrowDirection classify(double[] pixels) {
        return ArrowDirection.fromIndex(ClassifierEvaluator.argmax(probabilities(pixels)));
    }

    /**
     * Вычисляет метрики модели на наборе, не обновляя её параметры.
     *
     * @param dataset размеченный набор оценки
     * @return accuracy, cross-entropy и confusion matrix
     */
    public ArrowMetrics evaluate(ArrowDataset dataset) {
        return evaluator.evaluate(dataset);
    }

    /** @return число обучаемых весов и смещений модели */
    public int parameterCount() { return network.parameterCount(); }

    /** @return независимый снимок матриц весов для UI */
    public NetworkWeights weightsSnapshot() { return network.weightsSnapshot(); }

    // Пример: обучаем сеть на одном наборе стрелок, а точность проверяем на другом.
    public static void main(String[] args) throws IOException {
        Path data = Files.isDirectory(Path.of("practice6/data")) ? Path.of("practice6/data") : Path.of("data");
        ArrowDataset train = ArrowDataset.loadCsv(data.resolve("arrows-train.csv"));
        ArrowDataset test = ArrowDataset.loadCsv(data.resolve("arrows-test.csv"));
        ArrowRecognizer model = new ArrowRecognizer(20261124L);

        System.out.println("Обучение: " + train.size() + ", проверка: " + test.size());
        System.out.println("Эпоха   Ошибка на тесте   Точность");
        show(0, model.evaluate(test));
        for (int epoch = 1; epoch <= 30; epoch++) {
            model.trainEpoch(train, 32, 0.15);
            if (epoch == 1 || epoch % 5 == 0) show(epoch, model.evaluate(test));
        }

        System.out.println("Строки — верный ответ, столбцы — ответ сети");
        System.out.println("         Вверх  Вправо   Вниз  Влево");
        int[][] counts = model.evaluate(test).confusionMatrix();
        for (ArrowDirection direction : ArrowDirection.values()) {
            System.out.printf("%-8s", direction.russianName());
            for (int count : counts[direction.index()]) System.out.printf("%7d", count);
            System.out.println();
        }
    }

    static void show(int epoch, ArrowMetrics metrics) {
        System.out.printf("%5d %16.4f %10.1f%%%n", epoch, metrics.crossEntropy(), metrics.accuracy() * 100);
    }
}
