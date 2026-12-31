class LRUCache {
    private static class Pair {
        int key;
        int value;
        Pair prev;
        Pair next;

        Pair(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final Map<Integer, Pair> cache;
    private final int capacity;

    private Pair head;
    private Pair tail;

    public LRUCache(int capacity) {
        this.cache = new HashMap();
        this.capacity = capacity;
        this.tail = new Pair(0, 0);
        this.head = new Pair(0, 0);
        tail.next = head;
        head.prev = tail;
    }
    
    public int get(int key) {
        var pair = cache.get(key);
        if (pair == null) {
            return -1;
        }
        remove(pair);
        addToEnd(pair);

        return pair.value;
    }
    
    public void put(int key, int value) {
        Pair pair = cache.get(key);
        if (pair == null) {
            pair = new Pair(key, value);
        } else {
            remove(pair);
            pair.value = value;
        }

        addToEnd(pair);
        cache.put(key, pair);

        if (cache.size() > capacity) {
            var node = tail.next;
            remove(node);
            cache.remove(node.key);
        }
    }

    private void remove(Pair pair) {
        var prev = pair.prev;
        var next = pair.next;
        prev.next = next;
        next.prev = prev;
    }

    private void addToEnd(Pair pair) {
        var old = head.prev;
        old.next = pair;
        pair.prev = old;
        pair.next = head;
        head.prev = pair;
    }
}
