import java.util.*;

public class SkipListNode<T> {
    T value;
    List<SkipListNode<T>> forward;

    SkipListNode(T value, int level) {
        this.value = value;
        this.forward = new ArrayList<>(Collections.nCopies(level + 1, null));
    }
}
