package firstTask;

public class Pair<K, V> {

    private K key;
    private V value;

    public K getFirst() {
        return this.key;
    }

    public V getSecond() {
        return this.value;
    }

    public void setFirst(K key) {
        this.key = key;
    }

    public void setSecond(V value) {
        this.value = value;
    }
}
