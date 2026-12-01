package practice5;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Табличный Q-learning без знания модели среды: агент только делает ходы и получает награды.
// Q(s,a) <- Q(s,a) + alpha * (r + gamma * max_a' Q(s',a') - Q(s,a)),
// награда -1 за ход, эпизод завершается в цели или по лимиту шагов.
// Исследование: epsilon-жадная стратегия, epsilon линейно убывает от 1 до epsMin.
public class QLearningSolver {

    // результат обучения вместе с моментом, когда жадная политика впервые стала оптимальной
    public record QResult(SolveResult result, int convergedEpisode, long convergedSteps) {
    }

    public static QResult solve(Maze m, long seed, int episodes, int maxStepsPerEpisode,
                                double alpha, double gamma, double epsMin, int optimalLength) {
        Random rnd = new Random(seed);
        double[][] q = new double[m.states()][Maze.ACTIONS];
        long totalSteps = 0;
        int successes = 0;
        int convergedEpisode = -1;
        long convergedSteps = -1;
        int decayEpisodes = Math.max(1, (int) (episodes * 0.8));

        for (int ep = 0; ep < episodes; ep++) {
            double eps = Math.max(epsMin, 1.0 - (double) ep / decayEpisodes);
            int s = m.start;
            boolean reached = false;
            for (int t = 0; t < maxStepsPerEpisode; t++) {
                int a = rnd.nextDouble() < eps ? rnd.nextInt(Maze.ACTIONS) : argmax(q[s], rnd);
                int next = m.step(s, a);
                double reward = -1;
                double target = next == m.goal ? reward : reward + gamma * max(q[next]);
                q[s][a] += alpha * (target - q[s][a]);
                totalSteps++;
                s = next;
                if (s == m.goal) {
                    reached = true;
                    break;
                }
            }
            if (reached) {
                successes++;
            }
            if (convergedEpisode < 0) {
                List<Integer> p = greedyPath(m, q);
                if (p != null && p.size() - 1 == optimalLength) {
                    convergedEpisode = ep + 1;
                    convergedSteps = totalSteps;
                }
            }
        }

        List<Integer> path = greedyPath(m, q);
        int len = path == null ? -1 : path.size() - 1;
        SolveResult r = new SolveResult("Q-learning", len, totalSteps, episodes,
                (double) successes / episodes, path == null ? List.of() : path);
        return new QResult(r, convergedEpisode, convergedSteps);
    }

    // путь по жадной политике; null, если политика зацикливается или упирается в стену
    static List<Integer> greedyPath(Maze m, double[][] q) {
        List<Integer> path = new ArrayList<>();
        boolean[] visited = new boolean[m.states()];
        int s = m.start;
        path.add(s);
        visited[s] = true;
        while (s != m.goal) {
            int a = argmaxFirst(q[s]);
            int t = m.step(s, a);
            if (t == s || visited[t]) {
                return null;
            }
            s = t;
            visited[s] = true;
            path.add(s);
        }
        return path;
    }

    private static double max(double[] row) {
        double best = row[0];
        for (double x : row) {
            best = Math.max(best, x);
        }
        return best;
    }

    // при равных значениях действие выбирается случайно, иначе агент застревает у стены
    private static int argmax(double[] row, Random rnd) {
        double best = max(row);
        int cnt = 0;
        int choice = 0;
        for (int a = 0; a < row.length; a++) {
            if (row[a] == best) {
                cnt++;
                if (rnd.nextInt(cnt) == 0) {
                    choice = a;
                }
            }
        }
        return choice;
    }

    private static int argmaxFirst(double[] row) {
        int best = 0;
        for (int a = 1; a < row.length; a++) {
            if (row[a] > row[best]) {
                best = a;
            }
        }
        return best;
    }
}
