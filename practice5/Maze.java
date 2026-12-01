package practice5;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

// Лабиринт на сетке: '#' - стена, '.' - проход.
// Генерация: рандомизированный обход в глубину (идеальный лабиринт),
// затем удаление части стен, чтобы появились циклы и несколько маршрутов.
// Старт в левом верхнем углу, цель в правом нижнем.
public class Maze {

    static final int[] DR = {-1, 1, 0, 0};
    static final int[] DC = {0, 0, -1, 1};
    static final int ACTIONS = 4;

    final int h;
    final int w;
    final boolean[][] wall;
    final int start;
    final int goal;

    private Maze(boolean[][] wall) {
        this.h = wall.length;
        this.w = wall[0].length;
        this.wall = wall;
        this.start = id(1, 1);
        this.goal = id(h - 2, w - 2);
    }

    // size - нечетный размер стороны, loopShare - доля дополнительно убираемых стен
    static Maze generate(int size, long seed, double loopShare) {
        if (size < 5 || size % 2 == 0) {
            throw new IllegalArgumentException("размер должен быть нечетным и не меньше 5");
        }
        Random rnd = new Random(seed);
        boolean[][] wall = new boolean[size][size];
        for (boolean[] row : wall) {
            java.util.Arrays.fill(row, true);
        }

        // обход в глубину по клеткам с нечетными координатами
        Deque<int[]> stack = new ArrayDeque<>();
        wall[1][1] = false;
        stack.push(new int[]{1, 1});
        List<Integer> dirs = new ArrayList<>(List.of(0, 1, 2, 3));
        while (!stack.isEmpty()) {
            int[] cur = stack.peek();
            Collections.shuffle(dirs, rnd);
            boolean moved = false;
            for (int d : dirs) {
                int nr = cur[0] + 2 * DR[d];
                int nc = cur[1] + 2 * DC[d];
                if (nr > 0 && nr < size - 1 && nc > 0 && nc < size - 1 && wall[nr][nc]) {
                    wall[cur[0] + DR[d]][cur[1] + DC[d]] = false;
                    wall[nr][nc] = false;
                    stack.push(new int[]{nr, nc});
                    moved = true;
                    break;
                }
            }
            if (!moved) {
                stack.pop();
            }
        }

        // внутренние стены между двумя проходами, удаление создает цикл
        List<int[]> candidates = new ArrayList<>();
        for (int r = 1; r < size - 1; r++) {
            for (int c = 1; c < size - 1; c++) {
                if (!wall[r][c]) {
                    continue;
                }
                boolean vertical = r % 2 == 1 && c % 2 == 0;
                boolean horizontal = r % 2 == 0 && c % 2 == 1;
                if (vertical || horizontal) {
                    candidates.add(new int[]{r, c});
                }
            }
        }
        Collections.shuffle(candidates, rnd);
        int remove = (int) Math.round(candidates.size() * loopShare);
        for (int i = 0; i < remove; i++) {
            int[] p = candidates.get(i);
            wall[p[0]][p[1]] = false;
        }
        return new Maze(wall);
    }

    int id(int r, int c) {
        return r * w + c;
    }

    int row(int s) {
        return s / w;
    }

    int col(int s) {
        return s % w;
    }

    int states() {
        return h * w;
    }

    boolean free(int s) {
        return !wall[row(s)][col(s)];
    }

    int freeCells() {
        int cnt = 0;
        for (int s = 0; s < states(); s++) {
            if (free(s)) {
                cnt++;
            }
        }
        return cnt;
    }

    // детерминированный переход: в стену агент не проходит и остается на месте
    int step(int s, int a) {
        int nr = row(s) + DR[a];
        int nc = col(s) + DC[a];
        if (nr < 0 || nr >= h || nc < 0 || nc >= w || wall[nr][nc]) {
            return s;
        }
        return id(nr, nc);
    }

    String render(List<Integer> path) {
        char[][] g = new char[h][w];
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                g[r][c] = wall[r][c] ? '#' : ' ';
            }
        }
        if (path != null) {
            for (int s : path) {
                g[row(s)][col(s)] = '*';
            }
        }
        g[row(start)][col(start)] = 'S';
        g[row(goal)][col(goal)] = 'G';
        StringBuilder sb = new StringBuilder();
        for (char[] line : g) {
            sb.append(line).append('\n');
        }
        return sb.toString();
    }
}
