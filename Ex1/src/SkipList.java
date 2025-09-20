import java.util.*;

public class SkipList<T extends Comparable<T>> {
    private static final double P = 0.5;
    private static final int MAX_LEVEL = 16;
    private final SkipListNode<T> head = new SkipListNode<>(null, MAX_LEVEL);
    private int level = 0;
    private final Random rand = new Random();

    private int randomLevel() {
        int lvl = 0;
        while (lvl < MAX_LEVEL && rand.nextDouble() < P) lvl++;
        return lvl;
    }

    public void insert(T value) {
        SkipListNode<T> cur = head;
        SkipListNode<T>[] update = new SkipListNode[MAX_LEVEL + 1];
        for (int i = level; i >= 0; i--) {
            while (cur.forward.get(i) != null && cur.forward.get(i).value.compareTo(value) < 0)
                cur = cur.forward.get(i);
            update[i] = cur;
        }
        cur = cur.forward.get(0);
        if (cur == null || !cur.value.equals(value)) {
            int lvl = randomLevel();
            if (lvl > level) {
                for (int i = level + 1; i <= lvl; i++) update[i] = head;
                level = lvl;
            }
            SkipListNode<T> newNode = new SkipListNode<>(value, lvl);
            for (int i = 0; i <= lvl; i++) {
                newNode.forward.set(i, update[i].forward.get(i));
                update[i].forward.set(i, newNode);
            }
        }
    }

    public boolean contains(T value) {
        SkipListNode<T> cur = head;
        for (int i = level; i >= 0; i--) {
            while (cur.forward.get(i) != null && cur.forward.get(i).value.compareTo(value) < 0)
                cur = cur.forward.get(i);
        }
        cur = cur.forward.get(0);
        return cur != null && cur.value.equals(value);
    }
}
