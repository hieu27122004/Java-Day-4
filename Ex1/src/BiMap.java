import java.util.*;

public class BiMap<K, V> {
    private final Map<K, V> keyToValue = new HashMap<>();
    private final Map<V, K> valueToKey = new HashMap<>();

    public void put(K key, V value) {
        if (keyToValue.containsKey(key)) valueToKey.remove(keyToValue.get(key));
        if (valueToKey.containsKey(value)) keyToValue.remove(valueToKey.get(value));
        keyToValue.put(key, value);
        valueToKey.put(value, key);
    }

    public V getValue(K key) { return keyToValue.get(key); }
    public K getKey(V value) { return valueToKey.get(value); }
    public void removeByKey(K key) {
        if (!keyToValue.containsKey(key)) return;
        V value = keyToValue.remove(key);
        valueToKey.remove(value);
    }
    public void removeByValue(V value) {
        if (!valueToKey.containsKey(value)) return;
        K key = valueToKey.remove(value);
        keyToValue.remove(key);
    }
    public int size() { return keyToValue.size(); }
    public Set<K> keySet() { return keyToValue.keySet(); }
    public Set<V> valueSet() { return valueToKey.keySet(); }
}
