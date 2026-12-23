public class MyHashMap<K, V> {
    private Object[] hashArray;
    private int size;
    private MyHashSet<K> keySet;

    public MyHashMap() {
        hashArray = new Object[10000000];
        size = 0;
        keySet = new MyHashSet<>();
    }

    @SuppressWarnings("unchecked")
    public V put(K key, V value) {
        Object prev = hashArray[key.hashCode()];
        hashArray[key.hashCode()] = value;
        if (prev != null) {
            keySet.remove(key);
            keySet.add(key);
        } else {
            keySet.add(key);
            size++;
        }
        return (V) prev;
    }

    @SuppressWarnings("unchecked")
    public V get(Object key) {
        return (V) hashArray[key.hashCode()];
    }

    @SuppressWarnings("unchecked")
    public V remove(Object key) {
        Object removed = hashArray[key.hashCode()];
        hashArray[key.hashCode()] = null;
        keySet.remove(key);
        size--;
        return (V) removed;
    }

    public int size() {
        return size;
    }

    public MyHashSet<K> keySet() {
        return keySet;
    }
}