// Плавно скрыть картинку слева направо.
package pavlov24.imagelab.animation;

import pavlov24.imagelab.ExampleImage;
import pavlov24.imagelab.model.ImageData;
import pavlov24.imagelab.model.SliderSpec;

import java.util.List;
import java.util.Map;

/** Постепенно скрывает изображение слева направо мягкой движущейся волной. */
public final class DisappearWaveEffect implements AnimationEffect {
    // Набор параметров совпадает с появлением; обратное действие задаётся дополнением маски до единицы.
    private static final List<SliderSpec> PARAMETERS = List.of(
            new SliderSpec("duration", "Длительность (с)", 1, 8, 0.5, 3),
            new SliderSpec("softness", "Мягкость границы", 0.01, 0.5, 0.01, 0.08));

    @Override public String id() { return "disappear-wave"; }
    @Override public String title() { return "Исчезновение волной"; }
    @Override public AnimationKind kind() { return AnimationKind.DISAPPEAR; }
    @Override public List<SliderSpec> parameters() { return PARAMETERS; }

    @Override public ImageData render(ImageData source, double progress, Map<String, Double> parameters) {
        double softness = parameters.get("softness");
        return AnimationEffectSupport.scaleByOpacity(source,
                (x, y) -> 1 - AnimationEffectSupport.wave(x, source.width(), progress, softness));
    }

    public static void main(String[] args) {
        ImageData image = ExampleImage.create();
        DisappearWaveEffect effect = new DisappearWaveEffect();
        System.out.println(effect.title());
        for (double t : new double[]{0, 0.5, 1}) {
            ImageData frame = effect.render(image, t, Map.of("softness", 0.1));
            ExampleImage.show("Время: " + t, frame);
        }
    }
}
