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

public class Main {

    public static void main(String[] args) {
        int[] sizes = {5, 10, 15};
        long[] seeds = {1, 2, 3};

        System.out.println("| Лабиринт | seed | Метод | Длина пути | Шагов обучения | Успешных эпизодов |");
        System.out.println("|---|---|---|---|---|---|");
        for (int size : sizes) {
            for (long seed : seeds) {
                Maze maze = MazeGenerator.generate(size, size, seed);
                String name = size + "x" + size;

                MazeGraphAdapter mazeGraph = new MazeGraphAdapter(maze);
                int startId = mazeGraph.idOf(maze.start());
                int goalId = mazeGraph.idOf(maze.goal());
                BfsResult bfs = BreadthFirstSearch.findPath(mazeGraph.graph(), startId, goalId);
                System.out.println("| " + name + " | " + seed + " | BFS: | " + bfs.pathLength()
                        + " | " + bfs.visitedVertices() + " | - |");

                ValueIterationResult planning = new ValueIteration(maze, 0.95, 1e-6, 10_000).solve();
                System.out.println("| " + name + " | " + seed + " | Value Iteration: | " + planning.pathLength()
                        + " | " + planning.updates() + " | - |");

                QLearningAgent agent = new QLearningAgent(
                        maze, maze.states(), maze.start(),
                        0.5, 0.95, 1.0, 0.995, 0.05, seed);
                QLearningResult learning = agent.train(2_000, 4 * maze.states().length);
                double percent = 100.0 * learning.successfulEpisodes() / learning.episodes();
                System.out.println("| " + name + " | " + seed + " | Q-learning: | " + learning.pathLength()
                        + " | " + learning.totalSteps() + " | "
                        + String.format(java.util.Locale.ROOT, "%.1f", percent) + "% |");
            }
        }
    }
}
