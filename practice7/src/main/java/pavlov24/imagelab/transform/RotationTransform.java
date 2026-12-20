// Повернуть изображение вокруг центра на заданный угол.
package pavlov24.imagelab.transform;

import pavlov24.imagelab.ExampleImage;
import pavlov24.imagelab.model.ImageData;

import java.util.Map;

/** Поворачивает изображение вокруг центра обратным преобразованием координат. */
public final class RotationTransform extends AbstractImageTransform {
    public RotationTransform() {
        super("rotation", "Поворот",
                "Обратное преобразование координат вокруг центра; билинейная интерполяция заполняет промежуточные позиции.",
                slider("angle", "Угол поворота", -180, 180, 1, 0));
    }

    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        double angle = Math.toRadians(parameters.get("angle"));
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        // При повороте на 90° или 180° погрешность sin/cos может вывести край за границу.
        if (Math.abs(cos) < 1e-12) cos = 0;
        if (Math.abs(sin) < 1e-12) sin = 0;
        double cx = (source.width() - 1) / 2.0;
        double cy = (source.height() - 1) / 2.0;
        ImageData result = ImageMatrices.newRgbImage(source.width(), source.height());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                double dx = x - cx;
                double dy = y - cy;
                // Ищем исходную точку для каждого пикселя результата, чтобы при повороте не было пропусков.
                double srcX = cx + dx * cos + dy * sin;
                double srcY = cy - dx * sin + dy * cos;
                result.setArgb(x, y, ImageMatrices.bilinear(source, srcX, srcY));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ImageData image = ExampleImage.create();
        ExampleImage.show("Исходная яркость", image);
        RotationTransform rotation = new RotationTransform();
        ExampleImage.show("Поворот на 90°", rotation.apply(image, Map.of("angle", 90.0)));
    }
}
