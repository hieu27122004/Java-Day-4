import java.util.*;

public class CircularBuffer<E> implements Iterable<E> {
    private final E[] buffer;
    private int head = 0, tail = 0, size = 0;

    @SuppressWarnings("unchecked")
    public CircularBuffer(int capacity) {
        buffer = (E[]) new Object[capacity];
    }

    public void add(E e) {
        buffer[tail] = e;
        if (size == buffer.length) head = (head + 1) % buffer.length;
        else size++;
        tail = (tail + 1) % buffer.length;
    }

    public E get(int idx) {
        if (idx < 0 || idx >= size) throw new IndexOutOfBoundsException();
        return buffer[(head + idx) % buffer.length];
    }

    public int size() { return size; }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int cnt = 0;
            public boolean hasNext() { return cnt < size; }
            public E next() { return get(cnt++); }
        };
    }
}
