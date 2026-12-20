package pavlov24.imagelab;

import pavlov24.imagelab.model.ImageData;

import java.awt.Color;

public class ExampleImage {
    public static ImageData create() {
        ImageData image = ImageData.createRgb(3, 3);
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                int gray = (3 * y + x) * 30;
                image.setArgb(x, y, new Color(gray, gray, gray).getRGB());
            }
        }
        return image;
    }

    public static void show(String name, ImageData image) {
        System.out.println(name);
        for (int y = 0; y < image.height(); y++) {
            for (int x = 0; x < image.width(); x++) {
                System.out.printf("%4d", new Color(image.argbAt(x, y)).getRed());
            }
            System.out.println();
        }
    }
}
