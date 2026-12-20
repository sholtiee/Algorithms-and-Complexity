// Размыть изображение в оттенках серого обычным или блочным умножением матриц.
package pavlov24.imagelab.transform;

import pavlov24.imagelab.ExampleImage;
import pavlov24.imagelab.model.ImageData;

import java.awt.Color;
import java.util.Map;

/** Демонстрирует сепарабельное размытие двумя матричными произведениями. */
public final class MatrixBlurTransform extends AbstractImageTransform {
    public MatrixBlurTransform() {
        super("matrix", "Умножение матриц",
                "Серое изображение A размывается как C = Hy · A · Hxᵀ. Наивный и блочный алгоритмы дают одинаковый результат.",
                slider("radius", "Радиус усреднения", 1, 4, 1, 1),
                slider("algorithm", "Алгоритм: 0 — обычный, 1 — блочный", 0, 1, 1, 0));
    }

    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        int radius = (int) Math.round(parameters.get("radius"));
        boolean blocked = parameters.get("algorithm") >= 0.5;
        double[][] a = toGrayMatrix(source);
        double[][] hy = ImageMatrices.averagingMatrix(source.height(), radius);
        double[][] hx = ImageMatrices.averagingMatrix(source.width(), radius);
        // Hy слева усредняет соседние строки, а Hxᵀ справа — соседние столбцы.
        double[][] vertical = multiply(hy, a, blocked);
        double[][] c = multiply(vertical, ImageMatrices.transpose(hx), blocked);
        return toGrayImage(c);
    }

    /** Выбирает публичную реализацию умножения, соответствующую режиму вкладки. */
    private double[][] multiply(double[][] left, double[][] right, boolean blocked) {
        if (blocked) return MatrixOperations.multiplyBlocked(left, right, 32);
        return MatrixOperations.multiply(left, right);
    }

    /** Переводит RGB-пиксели в матрицу яркости по стандартным весам каналов. */
    private double[][] toGrayMatrix(ImageData image) {
        double[][] matrix = new double[image.height()][image.width()];
        for (int y = 0; y < image.height(); y++) {
            for (int x = 0; x < image.width(); x++) {
                Color pixel = new Color(image.argbAt(x, y));
                matrix[y][x] = 0.299 * pixel.getRed() + 0.587 * pixel.getGreen() + 0.114 * pixel.getBlue();
            }
        }
        return matrix;
    }

    /** Преобразует числовую матрицу яркости обратно в RGB-картинку с одинаковыми каналами. */
    private ImageData toGrayImage(double[][] matrix) {
        ImageData image = ImageMatrices.newRgbImage(matrix[0].length, matrix.length);
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                int value = ImageMatrices.clamp((int) Math.round(matrix[y][x]));
                image.setArgb(x, y, new Color(value, value, value).getRGB());
            }
        }
        return image;
    }

    public static void main(String[] args) {
        ImageData image = ExampleImage.create();
        ExampleImage.show("Исходная яркость", image);
        MatrixBlurTransform blur = new MatrixBlurTransform();
        ImageData simple = blur.apply(image, Map.of("radius", 1.0, "algorithm", 0.0));
        ImageData blocked = blur.apply(image, Map.of("radius", 1.0, "algorithm", 1.0));
        ExampleImage.show("Обычное умножение", simple);
        ExampleImage.show("Блочное умножение", blocked);
        for (int y = 0; y < image.height(); y++) {
            for (int x = 0; x < image.width(); x++) {
                if (simple.argbAt(x, y) != blocked.argbAt(x, y)) throw new AssertionError("Разные результаты");
            }
        }
        System.out.println("Результаты совпали.");
    }
}
