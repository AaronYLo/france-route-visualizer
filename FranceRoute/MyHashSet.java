public class MyHashSet<E> {
    private Object[] hashArray;
    private DLList<E> list;
    private int size;

    public MyHashSet() {
        size = 0;
        hashArray = new Object[10000000];
        list = new DLList<>();
    }

    public boolean add(E e) {
        int index = e.hashCode();
        if (hashArray[index] == null) {
            hashArray[index] = e;
            list.add(e);
            size++;
            return true;
        }
        return false;
    }

    public void clear() {
        hashArray = new Object[10000000];
        list = new DLList<>();
        size = 0;
    }

    public boolean contains(Object o) {
        if (hashArray[o.hashCode()] != null && hashArray[o.hashCode()].equals(o)) {
            return true;
        }
        return false;
    }

    public boolean remove(Object o) {
        if (hashArray[o.hashCode()] == null) {
            return false;
        }
        hashArray[o.hashCode()] = null;
        list.remove(o);
        size--;
        return true;
    }

    public int size() {
        return size;
    }

    public DLList<E> toDLList() {
        return list;
    }
}
