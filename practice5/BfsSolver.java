package practice5;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// Поиск в ширину по графу клеток. Модель среды известна, обучения нет.
// Сложность: O(V + E) = O(h * w); память O(h * w)
public class BfsSolver {

    public static SolveResult solve(Maze m) {
        int[] parent = new int[m.states()];
        Arrays.fill(parent, -2);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(m.start);
        parent[m.start] = -1;
        long expanded = 0;
        while (!q.isEmpty()) {
            int s = q.poll();
            expanded++;
            if (s == m.goal) {
                break;
            }
            for (int a = 0; a < Maze.ACTIONS; a++) {
                int t = m.step(s, a);
                if (t != s && parent[t] == -2) {
                    parent[t] = s;
                    q.add(t);
                }
            }
        }
        if (parent[m.goal] == -2) {
            return new SolveResult("BFS", -1, expanded, 1, 0.0, List.of());
        }
        List<Integer> path = new ArrayList<>();
        for (int s = m.goal; s != -1; s = parent[s]) {
            path.add(s);
        }
        Collections.reverse(path);
        return new SolveResult("BFS", path.size() - 1, expanded, 1, 1.0, path);
    }
}
