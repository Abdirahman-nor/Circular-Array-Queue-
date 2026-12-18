package ArrayQueue;

public class CircularArrayQueue<T> {
    private final static int DEFAULT_CAPACITY = 4;
    private int front, rear, count;
    private T[] queue;

    public CircularArrayQueue(int initialCapacity) {
        front = rear = count = 0;
        queue = (T[]) (new Object[initialCapacity]);
    }

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    // 1. enqueue
    public void enqueue(T element) {
        if (isFull())
            expandCapacity();
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    // 2. dequeue
    public T dequeue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        T result = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;
        return result;
    }

    // 3. size
    public int size() {
        return count;
    }

    // 4. isEmpty
    public boolean isEmpty() {
        return count == 0;
    }

    // 5. isFull
    public boolean isFull() {
        return count == queue.length;
    }

    // 6. printQueue
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("    (queue is empty)");
            return;
        }
        int index = front;
        for (int i = 0; i < count; i++) {
            System.out.println("    " + (i + 1) + ". " + queue[index]);
            index = (index + 1) % queue.length;
        }
    }

    // 7. expandCapacity
    public void expandCapacity() {
        T[] larger = (T[]) new Object[queue.length * 2];
        for (int scan = 0; scan < count; scan++) {
            larger[scan] = queue[front];
            front = (front + 1) % queue.length;
        }
        front = 0;
        rear = count;                 // next free slot (fixed)
        queue = larger;
    }

    // helpers used to show results in the test
    public int getFront() {
        return front;
    }

    public int getRear() {          // index of the last (newest) element
        if (isEmpty())
            return -1;
        return (rear - 1 + queue.length) % queue.length;
    }

    public int getCapacity() {
        return queue.length;
    }

    public String status() {
        return "size=" + count + ", capacity=" + queue.length + ", front=" + getFront()
                + ", rear=" + getRear() + ", isEmpty=" + isEmpty() + ", isFull=" + isFull();
    }


}