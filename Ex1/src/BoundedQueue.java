import java.util.*;

public class BoundedQueue<E> implements Queue<E> {
    private final E[] elements;
    private int head = 0, tail = 0, size = 0;
    private final int capacity;

    @SuppressWarnings("unchecked")
    public BoundedQueue(int capacity) {
        this.capacity = capacity;
        this.elements = (E[]) new Object[capacity];
    }

    @Override
    public boolean offer(E e) {
        if (size == capacity) return false;
        elements[tail] = e;
        tail = (tail + 1) % capacity;
        size++;
        return true;
    }

    @Override
    public E poll() {
        if (size == 0) return null;
        E value = elements[head];
        elements[head] = null;
        head = (head + 1) % capacity;
        size--;
        return value;
    }

    @Override
    public E peek() {
        return (size == 0) ? null : elements[head];
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public boolean contains(Object o) {
        for (E e : elements)
            if (Objects.equals(e, o)) return true;
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        // Duyệt đúng theo thứ tự hàng đợi, chỉ các phần tử còn hiệu lực
        return new Iterator<E>() {
            private int count = 0;
            public boolean hasNext() { return count < size; }
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                E val = elements[(head + count) % capacity];
                count++;
                return val;
            }
        };
    }

    @Override
    public Object[] toArray() {
        Object[] arr = new Object[size];
        for (int i = 0; i < size; i++) {
            arr[i] = elements[(head + i) % capacity];
        }
        return arr;
    }

    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < size) {
            // Tạo mảng mới đúng kiểu
            return (T[]) Arrays.copyOf(toArray(), size, a.getClass());
        }
        for (int i = 0; i < size; i++) {
            a[i] = (T) elements[(head + i) % capacity];
        }
        if (a.length > size) a[size] = null;
        return a;
    }

    @Override
    public boolean remove(Object o) { throw new UnsupportedOperationException(); }

    @Override
    public boolean containsAll(Collection<?> c) { throw new UnsupportedOperationException(); }

    @Override
    public boolean addAll(Collection<? extends E> c) { throw new UnsupportedOperationException(); }

    @Override
    public boolean removeAll(Collection<?> c) { throw new UnsupportedOperationException(); }

    @Override
    public boolean retainAll(Collection<?> c) { throw new UnsupportedOperationException(); }

    @Override
    public void clear() {
        Arrays.fill(elements, null);
        head = tail = size = 0;
    }

    @Override
    public boolean add(E e) { return offer(e); }

    @Override
    public E remove() {
        E e = poll();
        if (e == null) throw new NoSuchElementException();
        return e;
    }

    @Override
    public E element() {
        E e = peek();
        if (e == null) throw new NoSuchElementException();
        return e;
    }
}
