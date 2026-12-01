package practice5;

import java.util.List;

// pathLength - число ходов от старта до цели (-1, если путь не найден)
// learningSteps - трудоемкость: раскрытые вершины (BFS), обновления Беллмана (VI),
//                 шаги взаимодействия со средой (Q-learning)
// iterations - проходы по состояниям (VI) или эпизоды (Q-learning), для BFS 1
// successRate - доля успешных эпизодов
public record SolveResult(String method, int pathLength, long learningSteps,
                          int iterations, double successRate, List<Integer> path) {
}
