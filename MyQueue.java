import java.util.NoSuchElementException;

public class MyQueue<T> {
    private final MyDoublyLinkedList<T> list;
    public MyQueue() {
        this.list = new MyDoublyLinkedList<>();
    }
    public void enqueue(T element) {
        list.addLast(element);
    }
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.removeFirst();
    }
    public T top() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.get(0);
    }
    public int size() {
        return list.size();
    }
    public boolean isEmpty() {
        return list.isEmpty();
    }
    @Override 
    public String toString() {
        return "Queue(front -> rear): " + list.toString();
    }
}
