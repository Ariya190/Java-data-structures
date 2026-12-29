import java.util.EmptyStackException;

public class MyStack<T> {
    private final MyArrayList<T> list;
    public MyStack() {
        list = new MyArrayList<>();
    }
    public void push (T element) {
        list.add(element);
    }
    public T top() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return list.remove(list.size() - 1);
    }
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return list.remove(list.size() - 1);
    }
    public int size() {
        return list.size();
    }
    public boolean isEmpty() {
        return list.isEmpty();
    }
    @Override 
    public String toString() {
        return "Stack(bottom -> top): " + list.toString();
    }
}
