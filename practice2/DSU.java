package practice2;

// Система непересекающихся множеств (DSU, Union-Find) для алгоритма Краскала.
// Каждое множество - дерево, parent[x] указывает на родителя, корень указывает сам на себя.
// Два элемента в одной группе, если у них один и тот же корень.
// Благодаря сжатию путей и рангу find и union работают почти за O(1).
public class DSU {
    private final int[] parent;
    private final int[] rank; // примерная высота дерева

    public DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i; // вначале каждый элемент сам по себе
        }
    }

    // найти корень множества; по дороге подвешиваем вершины прямо к корню (сжатие путей)
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // объединить множества a и b; false, если они уже были одним множеством
    public boolean union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return false;
        // низкое дерево подвешиваем к высокому (объединение по рангу)
        if (rank[ra] < rank[rb]) {
            parent[ra] = rb;
        } else if (rank[ra] > rank[rb]) {
            parent[rb] = ra;
        } else {
            parent[rb] = ra;
            rank[ra]++;
        }
        return true;
    }
}
