import java.util.*;

public class MultiMap<K, V> {
    private final Map<K, List<V>> map = new HashMap<>();

    public void put(K key, V value) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    public List<V> get(K key) {
        return map.getOrDefault(key, Collections.emptyList());
    }

    public boolean containsKey(K key) {
        return map.containsKey(key);
    }

    public int size() { return map.size(); }
    public Set<K> keySet() { return map.keySet(); }
}
