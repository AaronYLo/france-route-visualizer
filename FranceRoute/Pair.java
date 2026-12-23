public class Pair<E, V> {
    private E e;
    private V v;

    public Pair(E e, V v) {
        this.e = e;
        this.v = v;
    }

    public E getKey() {
        return e;
    }

    public V getValue() {
        return v;
    }

    public void setKey(E e) {
        this.e = e;
    }

    public void setValue(V v) {
        this.v = v;
    }
}
