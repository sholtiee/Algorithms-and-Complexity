package practice3;

public class MinHeap {
    private long[] dist = new long[8];
    private int[] vertex = new int[8];
    private int size = 0;

    public boolean isEmpty() {
        return size == 0;
    }

    public void add(long d, int v) {
        if (size == dist.length) {
            grow();
        }
        dist[size] = d;
        vertex[size] = v;
        int i = size;
        size++;
        // Поднимаем новую вершину, пока расстояние до неё меньше, чем до родителя.
        while (i > 0 && dist[(i - 1) / 2] > dist[i]) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    public long peekDist() {
        return dist[0];
    }

    public int poll() {
        int result = vertex[0];
        size--;
        // На место минимума ставим последний элемент и спускаем его к меньшему из детей.
        dist[0] = dist[size];
        vertex[0] = vertex[size];
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;
            if (left < size && dist[left] < dist[smallest]) {
                smallest = left;
            }
            if (right < size && dist[right] < dist[smallest]) {
                smallest = right;
            }
            if (smallest == i) {
                break;
            }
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
