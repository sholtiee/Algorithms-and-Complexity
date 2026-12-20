// Сравнить BFS, Value Iteration и Q-learning на разных лабиринтах.
package pavlov24;

import pavlov24.core.Maze;
import pavlov24.core.MazeGenerator;
import pavlov24.graph.BfsResult;
import pavlov24.graph.BreadthFirstSearch;
import pavlov24.graph.MazeGraphAdapter;
import pavlov24.planning.QLearningAgent;
import pavlov24.planning.QLearningResult;
import pavlov24.planning.ValueIteration;
import pavlov24.planning.ValueIterationResult;

import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        int[] sizes = {5, 10, 15};
        long[] seeds = {1, 2, 3};

        System.out.println("| Размер | seed | Метод | Длина пути | Шаги | Успех |");
        System.out.println("|---|---|---|---|---|---|");
        for (int size : sizes) {
            for (long seed : seeds) {
                Maze maze = MazeGenerator.generate(size, size, seed);
                compare(maze, seed);
            }
        }
    }

    static void compare(Maze maze, long seed) {
        // У всех рёбер одинаковый вес, поэтому BFS даёт кратчайший путь для сравнения.
        MazeGraphAdapter graph = new MazeGraphAdapter(maze);
        int start = graph.idOf(maze.start());
        int goal = graph.idOf(maze.goal());
        BfsResult bfs = BreadthFirstSearch.findPath(graph.graph(), start, goal);

        ValueIterationResult vi = new ValueIteration(maze, 0.95, 1e-6, 10_000).solve();

        QLearningAgent agent = new QLearningAgent(maze, maze.states(), maze.start(),
                0.5, 0.95, 1.0, 0.995, 0.05, seed);
        QLearningResult q = agent.train(2000, 4 * maze.stateCount());
        // Процент успеха считаем за всё обучение, а длину пути измеряем уже без случайных ходов.
        double percent = 100.0 * q.successfulEpisodes() / q.episodes();

        String row = "| " + maze.rowCount() + "x" + maze.columnCount() + " | " + seed + " | ";
        System.out.println(row + "BFS | " + bfs.pathLength() + " | " + bfs.visitedVertices() + " | — |");
        System.out.println(row + "Value Iteration | " + vi.pathLength() + " | " + vi.updates() + " | — |");
        System.out.printf(Locale.ROOT, "%sQ-learning | %d | %d | %.1f%% |%n",
                row, q.pathLength(), q.totalSteps(), percent);
    }
}
