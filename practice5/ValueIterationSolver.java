package practice5;

import java.util.ArrayList;
import java.util.List;

// Итерация по ценностям (Value Iteration) для MDP лабиринта.
// Награда -1 за каждый ход, цель - поглощающее состояние с V = 0.
// Синхронное обновление: V_{k+1}(s) = max_a [ -1 + gamma * V_k(s') ].
// Остановка, когда максимальное изменение за проход меньше theta.
// Сложность одного прохода O(|S| * |A|); проходов порядка максимального расстояния до цели.
public class ValueIterationSolver {

    public static SolveResult solve(Maze m, double gamma, double theta, int maxSweeps) {
        int n = m.states();
        double[] v = new double[n];
        long updates = 0;
        int sweeps = 0;
        while (sweeps < maxSweeps) {
            double[] next = new double[n];
            double delta = 0;
            for (int s = 0; s < n; s++) {
                if (!m.free(s) || s == m.goal) {
                    continue;
                }
                double best = Double.NEGATIVE_INFINITY;
                for (int a = 0; a < Maze.ACTIONS; a++) {
                    best = Math.max(best, -1 + gamma * v[m.step(s, a)]);
                }
                next[s] = best;
                delta = Math.max(delta, Math.abs(best - v[s]));
                updates++;
            }
            v = next;
            sweeps++;
            if (delta < theta) {
                break;
            }
        }

        // жадная политика по найденной функции ценности
        List<Integer> path = new ArrayList<>();
        boolean[] visited = new boolean[n];
        int s = m.start;
        path.add(s);
        visited[s] = true;
        while (s != m.goal) {
            int bestNext = s;
            double best = Double.NEGATIVE_INFINITY;
            for (int a = 0; a < Maze.ACTIONS; a++) {
                int t = m.step(s, a);
                if (t != s && v[t] > best) {
                    best = v[t];
                    bestNext = t;
                }
            }
            if (bestNext == s || visited[bestNext]) {
                return new SolveResult("Value Iteration", -1, updates, sweeps, 0.0, path);
            }
            s = bestNext;
            visited[s] = true;
            path.add(s);
        }
        return new SolveResult("Value Iteration", path.size() - 1, updates, sweeps, 1.0, path);
    }
}
