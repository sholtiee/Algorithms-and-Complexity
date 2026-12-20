package practice3;

public class IntQueue {
    private final int[] data;
    private int head = 0;
    private int tail = 0;

    public IntQueue(int capacity) {
        data = new int[capacity];
    }

    public void add(int x) {
        data[tail++] = x;
    }

    public int poll() {
        return data[head++];
    }

    public boolean isEmpty() {
        return head == tail;
    }
}
