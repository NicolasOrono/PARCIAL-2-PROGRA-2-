package AVL;

public class Entry<K extends Comparable<K>,V> implements Comparable<Entry<K,V>> {
	private K key;
	private V value;
	public Entry(K key, V value){
		this.key=key;
		this.value=value;
	}
	public K getKey() {
		return key;
	}
	public V getValue() {
		return value;
	}
	public void setKey(K newKey) {
		key=newKey;
	}
	public void setValue(V newValue) {
		value=newValue;
	}
	
	public int compareTo(Entry<K,V> otra) {
        // Comparación por edad
        return key.compareTo(otra.key);
    }

}
