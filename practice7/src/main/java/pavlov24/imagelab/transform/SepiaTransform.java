// Придать изображению оттенок сепии с заданной интенсивностью.
package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.awt.Color;
import java.util.Map;

/** Пример творческого эффекта: смешивает исходные цвета с оттенком сепии. */
public final class SepiaTransform extends AbstractImageTransform {
    public SepiaTransform() {
        super("creative", "Творческий эффект",
                "Сепия как смешивание RGB-каналов. Ползунок задаёт долю эффекта.",
                slider("amount", "Интенсивность сепии", 0, 1, 0.01, 1));
    }

    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        double amount = parameters.get("amount");
        ImageData result = ImageMatrices.newRgbImage(source.width(), source.height());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                Color pixel = new Color(source.argbAt(x, y));
                double gray = 0.299 * pixel.getRed() + 0.587 * pixel.getGreen() + 0.114 * pixel.getBlue();
                int sepiaRed = ImageMatrices.clamp((int) Math.round(gray * 1.07));
                int sepiaGreen = ImageMatrices.clamp((int) Math.round(gray * 0.74));
                int sepiaBlue = ImageMatrices.clamp((int) Math.round(gray * 0.43));
                int red = mix(pixel.getRed(), sepiaRed, amount);
                int green = mix(pixel.getGreen(), sepiaGreen, amount);
                int blue = mix(pixel.getBlue(), sepiaBlue, amount);
                result.setArgb(x, y, new Color(red, green, blue).getRGB());
            }
        }
        return result;
    }

    private int mix(int original, int sepia, double amount) {
        return ImageMatrices.clamp((int) Math.round(original * (1 - amount) + sepia * amount));
    }

    public static void main(String[] args) {
        ImageData image = ImageData.createRgb(1, 1);
        image.setArgb(0, 0, new Color(80, 140, 200).getRGB());
        SepiaTransform sepia = new SepiaTransform();
        for (double amount : new double[]{0, 0.5, 1}) {
            ImageData result = sepia.apply(image, Map.of("amount", amount));
            System.out.printf("Сепия %.0f%%: %s%n", amount * 100, new Color(result.argbAt(0, 0)));
        }
    }
}
