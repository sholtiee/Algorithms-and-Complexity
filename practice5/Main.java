package practice5;

import java.util.Locale;

// Сравнение BFS, Value Iteration и Q-learning на лабиринтах разного размера и с разными seed.
// Печатает таблицы в формате Markdown (используются в README.md).
public class Main {

    static final int[] SIZES = {11, 21, 31};
    static final long[] SEEDS = {1, 2, 3, 4, 5};
    static final double LOOP_SHARE = 0.10;

    // параметры Value Iteration
    static final double VI_GAMMA = 0.99;
    static final double VI_THETA = 1e-9;
    static final int VI_MAX_SWEEPS = 10_000;

    // параметры Q-learning
    static final double ALPHA = 0.5;
    static final double GAMMA = 0.99;
    static final double EPS_MIN = 0.05;

    static int episodesFor(int size) {
        return switch (size) {
            case 11 -> 500;
            case 21 -> 1500;
            default -> 3000;
        };
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Maze example = Maze.generate(11, 1, LOOP_SHARE);
        System.out.println("Пример лабиринта 11x11, seed 1, путь BFS:");
        System.out.println("```");
        System.out.print(example.render(BfsSolver.solve(example).path()));
        System.out.println("```");
        System.out.println();

        System.out.println("| Лабиринт | seed | Свободных клеток | BFS: длина | BFS: раскрыто вершин "
                + "| VI: длина | VI: проходов | VI: обновлений | Q: длина | Q: эпизодов | Q: шагов всего "
                + "| Q: эпизод сходимости | Q: шагов до сходимости | Q: доля успешных эпизодов |");
        System.out.println("|---|---|---|---|---|---|---|---|---|---|---|---|---|---|");

        double[][] agg = new double[SIZES.length][10];
        for (int i = 0; i < SIZES.length; i++) {
            int size = SIZES[i];
            for (long seed : SEEDS) {
                Maze m = Maze.generate(size, seed, LOOP_SHARE);
                int free = m.freeCells();

                SolveResult bfs = BfsSolver.solve(m);
                SolveResult vi = ValueIterationSolver.solve(m, VI_GAMMA, VI_THETA, VI_MAX_SWEEPS);
                int episodes = episodesFor(size);
                QLearningSolver.QResult qr = QLearningSolver.solve(m, seed, episodes, 4 * free,
                        ALPHA, GAMMA, EPS_MIN, bfs.pathLength());
                SolveResult q = qr.result();

                System.out.printf("| %dx%d | %d | %d | %d | %d | %d | %d | %d | %d | %d | %d | %d | %d | %.1f%% |%n",
                        size, size, seed, free,
                        bfs.pathLength(), bfs.learningSteps(),
                        vi.pathLength(), vi.iterations(), vi.learningSteps(),
                        q.pathLength(), q.iterations(), q.learningSteps(),
                        qr.convergedEpisode(), qr.convergedSteps(), 100 * q.successRate());

                double[] a = agg[i];
                a[0] += bfs.pathLength();
                a[1] += bfs.learningSteps();
                a[2] += vi.pathLength();
                a[3] += vi.iterations();
                a[4] += vi.learningSteps();
                a[5] += q.pathLength();
                a[6] += q.learningSteps();
                a[7] += qr.convergedEpisode();
                a[8] += qr.convergedSteps();
                a[9] += q.successRate();
                if (vi.pathLength() != bfs.pathLength() || q.pathLength() != bfs.pathLength()) {
                    System.out.println("Расхождение длины пути: " + size + "x" + size + ", seed " + seed);
                }
            }
        }

        int k = SEEDS.length;
        System.out.println();
        System.out.println("Средние значения по " + k + " seed:");
        System.out.println();
        System.out.println("| Лабиринт | Метод | Длина пути | Шагов обучения / вычислений | Итераций | Доля успешных эпизодов |");
        System.out.println("|---|---|---|---|---|---|");
        for (int i = 0; i < SIZES.length; i++) {
            double[] a = agg[i];
            String name = SIZES[i] + "x" + SIZES[i];
            System.out.printf("| %s | BFS | %.1f | %.0f раскрытых вершин | 1 обход | 100%% |%n",
                    name, a[0] / k, a[1] / k);
            System.out.printf("| %s | Value Iteration | %.1f | %.0f обновлений Беллмана | %.1f проходов | 100%% |%n",
                    name, a[2] / k, a[4] / k, a[3] / k);
            System.out.printf("| %s | Q-learning | %.1f | %.0f шагов (до сходимости %.0f) | %d эпизодов (сходимость на %.0f) | %.1f%% |%n",
                    name, a[5] / k, a[6] / k, a[8] / k, episodesFor(SIZES[i]), a[7] / k, 100 * a[9] / k);
        }
    }
}
