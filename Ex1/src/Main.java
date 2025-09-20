public class Main {
    public static void main(String[] args) {
        // Test BoundedQueue
        BoundedQueue<Integer> queue = new BoundedQueue<>(3);
        queue.offer(1); queue.offer(2); queue.offer(3);
        System.out.println(queue.poll()); // 1

        // Test BiMap
        BiMap<String, Integer> biMap = new BiMap<>();
        biMap.put("a", 1); biMap.put("b", 2);
        System.out.println(biMap.getKey(2)); // "b"

        // Test Trie
        Trie trie = new Trie();
        trie.insert("hello");
        System.out.println(trie.contains("hello")); // true

        // Test LRUCache
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "one"); cache.put(2, "two");
        cache.get(1); cache.put(3, "three");
        System.out.println(cache.keySet()); // [1,3]

        // Test MultiMap
        MultiMap<String, Integer> multiMap = new MultiMap<>();
        multiMap.put("a", 1); multiMap.put("a", 2);
        System.out.println(multiMap.get("a")); // [1,2]

        // Test CircularBuffer
        CircularBuffer<String> cb = new CircularBuffer<>(2);
        cb.add("x"); cb.add("y"); cb.add("z");
        for (String s : cb) System.out.println(s); // y z

        // Test SkipList
        SkipList<Integer> skipList = new SkipList<>();
        skipList.insert(5); skipList.insert(2);
        System.out.println(skipList.contains(2)); // true
    }
}
