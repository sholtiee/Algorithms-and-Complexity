package practice2;

// Своя очередь на массиве (первым пришел - первым вышел, FIFO).
// add и poll за O(1): элементы не сдвигаются, двигаются только индексы head и tail.
// Каждая вершина попадает в очередь не больше одного раза,
// поэтому массива длины n хватает и сдвигать элементы не нужно.
public class IntQueue {
    private final int[] data; // сами элементы
    private int head = 0;     // индекс элемента, который выйдет следующим
    private int tail = 0;     // индекс, куда запишется следующий элемент

    public IntQueue(int capacity) {
        data = new int[capacity];
    }

    // положить в конец очереди
    public void add(int x) {
        data[tail++] = x;
    }

    // взять из начала очереди
    public int poll() {
        return data[head++];
    }

    // очередь пуста, когда все записанные элементы уже взяты
    public boolean isEmpty() {
        return head == tail;
    }
}
