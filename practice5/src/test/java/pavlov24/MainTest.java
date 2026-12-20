package pavlov24;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void runsBfsValueIterationAndQLearningDemonstration() {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(output);
            Main.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        String[] rows = bytes.toString(StandardCharsets.UTF_8).lines().skip(2).toArray(String[]::new);
        assertEquals(27, rows.length);
        for (int i = 0; i < rows.length; i += 3) {
            String[] bfs = rows[i].split("[|]");
            assertEquals("BFS", bfs[3].trim());
            for (int j = i + 1; j <= i + 2; j++) {
                String[] result = rows[j].split("[|]");
                assertEquals(bfs[1], result[1]);
                assertEquals(bfs[2], result[2]);
                assertEquals(bfs[4], result[4], rows[j]);
            }
        }
    }
}
