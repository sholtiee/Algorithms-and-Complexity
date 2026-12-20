package practice2;

// Своя бинарная куча (min-heap) для алгоритма Дейкстры.
// Хранит пары (расстояние, вершина), сверху всегда пара с наименьшим расстоянием.
// Куча лежит в массиве: у элемента i дети 2i+1 и 2i+2, родитель (i-1)/2.
// Свойство кучи: родитель не больше детей, поэтому минимум всегда в [0].
// add и poll работают за O(log n) - высота дерева log n.
public class MinHeap {
    private long[] dist = new long[8]; // ключ: расстояние
    private int[] vertex = new int[8]; // значение: номер вершины
    private int size = 0;

    public boolean isEmpty() {
        return size == 0;
    }

    // добавить пару: кладем в конец и поднимаем вверх, пока родитель больше
    public void add(long d, int v) {
        if (size == dist.length) grow();
        dist[size] = d;
        vertex[size] = v;
        int i = size++;
        while (i > 0 && dist[(i - 1) / 2] > dist[i]) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    // расстояние у верхней (минимальной) пары
    public long peekDist() {
        return dist[0];
    }

    // забрать вершину с минимальным расстоянием:
    // на место корня ставим последний элемент и опускаем его вниз
    public int poll() {
        int result = vertex[0];
        size--;
        dist[0] = dist[size];
        vertex[0] = vertex[size];
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;
            if (left < size && dist[left] < dist[smallest]) smallest = left;
            if (right < size && dist[right] < dist[smallest]) smallest = right;
            if (smallest == i) break;
            swap(i, smallest);
            i = smallest;
        }
        return result;
    }

    private void swap(int a, int b) {
        long td = dist[a];
        dist[a] = dist[b];
        dist[b] = td;
        int tv = vertex[a];
        vertex[a] = vertex[b];
        vertex[b] = tv;
    }

    // массив закончился: создаем вдвое больше и копируем
    private void grow() {
        long[] newDist = new long[dist.length * 2];
        int[] newVertex = new int[vertex.length * 2];
        for (int i = 0; i < size; i++) {
            newDist[i] = dist[i];
            newVertex[i] = vertex[i];
        }
        dist = newDist;
        vertex = newVertex;
    }
}
