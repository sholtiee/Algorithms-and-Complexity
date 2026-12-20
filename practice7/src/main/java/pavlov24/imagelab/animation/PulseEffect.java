// Плавно уменьшать и восстанавливать яркость картинки в цикле.
package pavlov24.imagelab.animation;

import pavlov24.imagelab.ExampleImage;
import pavlov24.imagelab.model.ImageData;
import pavlov24.imagelab.model.SliderSpec;

import java.util.List;
import java.util.Map;

/** Создаёт циклическую пульсацию яркости исходного изображения. */
public final class PulseEffect implements AnimationEffect {
    // Период управляет скоростью цикла в UI; сила задаёт глубину изменения яркости.
    private static final List<SliderSpec> PARAMETERS = List.of(
            new SliderSpec("duration", "Период (с)", 1, 8, 0.5, 3),
            new SliderSpec("strength", "Интенсивность", 0, 1, 0.05, 0.5));

    @Override public String id() { return "pulse"; }
    @Override public String title() { return "Пульсация яркости"; }
    @Override public AnimationKind kind() { return AnimationKind.LOOP; }
    @Override public List<SliderSpec> parameters() { return PARAMETERS; }

    @Override public ImageData render(ImageData source, double progress, Map<String, Double> parameters) {
        double strength = parameters.get("strength");
        // За один период яркость меняется от 1 до 1 - strength и обратно.
        double brightness = 1 - strength * (1 - Math.cos(2 * Math.PI * progress)) / 2;
        return AnimationEffectSupport.scaleByOpacity(source, (x, y) -> brightness);
    }

    public static void main(String[] args) {
        ImageData image = ExampleImage.create();
        PulseEffect effect = new PulseEffect();
        System.out.println(effect.title());
        for (double t : new double[]{0, 0.5, 1}) {
            ImageData frame = effect.render(image, t, Map.of("strength", 0.5));
            ExampleImage.show("Время: " + t, frame);
        }
    }
}
