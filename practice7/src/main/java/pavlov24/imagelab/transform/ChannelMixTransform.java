// Изменить интенсивность красного, зелёного и синего каналов по отдельности.
package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.awt.Color;
import java.util.Map;

/** Независимо регулирует интенсивность красного, зелёного и синего каналов. */
public final class ChannelMixTransform extends AbstractImageTransform {
    public ChannelMixTransform() {
        super("channels", "Цветовые каналы",
                "Ползунки задают интенсивность каждого RGB-канала. В положении 100% изображение сохраняет исходные цвета.",
                slider("r", "Красный канал (%)", 0, 100, 1, 100),
                slider("g", "Зелёный канал (%)", 0, 100, 1, 100),
                slider("b", "Синий канал (%)", 0, 100, 1, 100));
    }

    /** Применяет формулы R'=rR, G'=gG, B'=bB к каждому пикселю изображения. */
    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        double r = parameters.get("r") / 100;
        double g = parameters.get("g") / 100;
        double b = parameters.get("b") / 100;
        ImageData result = ImageMatrices.newRgbImage(source.width(), source.height());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                Color pixel = new Color(source.argbAt(x, y));
                int red = ImageMatrices.clamp((int) Math.round(pixel.getRed() * r));
                int green = ImageMatrices.clamp((int) Math.round(pixel.getGreen() * g));
                int blue = ImageMatrices.clamp((int) Math.round(pixel.getBlue() * b));
                result.setArgb(x, y, new Color(red, green, blue).getRGB());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ImageData image = ImageData.createRgb(1, 1);
        Color color = new Color(200, 160, 90);
        image.setArgb(0, 0, color.getRGB());
        Map<String, Double> channels = Map.of("r", 0.0, "g", 50.0, "b", 100.0);
        ImageData result = new ChannelMixTransform().apply(image, channels);
        System.out.println("Цвет до: " + color);
        System.out.println("Красный 0%, зелёный 50%, синий 100%: " + new Color(result.argbAt(0, 0)));
    }
}
