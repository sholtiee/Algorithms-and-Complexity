// Плавно проявить картинку слева направо.
package pavlov24.imagelab.animation;

import pavlov24.imagelab.ExampleImage;
import pavlov24.imagelab.model.ImageData;
import pavlov24.imagelab.model.SliderSpec;

import java.util.List;
import java.util.Map;

/** Постепенно проявляет изображение слева направо мягкой движущейся волной. */
public final class AppearWaveEffect implements AnimationEffect {
    // Длительность использует планировщик в UI, а мягкость задаёт ширину переходной полосы.
    private static final List<SliderSpec> PARAMETERS = List.of(
            new SliderSpec("duration", "Длительность (с)", 1, 8, 0.5, 3),
            new SliderSpec("softness", "Мягкость границы", 0.01, 0.5, 0.01, 0.08));

    @Override public String id() { return "appear-wave"; }
    @Override public String title() { return "Появление волной"; }
    @Override public AnimationKind kind() { return AnimationKind.APPEAR; }
    @Override public List<SliderSpec> parameters() { return PARAMETERS; }

    @Override public ImageData render(ImageData source, double progress, Map<String, Double> parameters) {
        double softness = parameters.get("softness");
        return AnimationEffectSupport.scaleByOpacity(source,
                (x, y) -> AnimationEffectSupport.wave(x, source.width(), progress, softness));
    }

    public static void main(String[] args) {
        ImageData image = ExampleImage.create();
        AppearWaveEffect effect = new AppearWaveEffect();
        System.out.println(effect.title());
        for (double t : new double[]{0, 0.5, 1}) {
            ImageData frame = effect.render(image, t, Map.of("softness", 0.1));
            ExampleImage.show("Время: " + t, frame);
        }
    }
}
