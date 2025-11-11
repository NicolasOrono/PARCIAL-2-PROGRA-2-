package AVL;

import java.util.Comparator;

public class Heap<K extends Comparable<K>,V> implements PriorityQueue<K,V>{
	private AVL<Entry<K,V>> arbol;
	private int size;
	public Heap() {
		Comparator<Entry<K,V>> comp = new DefaultComparator<Entry<K,V>>();
		arbol = new AVL<Entry<K,V>>(comp);
	}
	public int size() {
		return size;
	} //devuelve la cantidad de elementos en la cola
	public boolean isEmpty() {
		return size==0;
	} //devuelve verdadero si la cola está vacía, sino falso
	public Entry<K,V> min(){
		return arbol.min();//devuelve pero no elimina el elemento más chico
	}
	public void insert(K key, V value) {
		Entry<K,V> nueva = new Entry<K,V>(key,value);
		arbol.insert(nueva);
		size++;//agrega el element V con prioridad K en la cola
	}
	public Entry<K,V> removeMin(){
		//más eficiente sería implementar removeMin en AVL y llamar directamente a ese método
		Entry<K,V> salida = arbol.min();
		if(salida!=null) {
			arbol.delete(salida);
			size--;
		}
		return salida;//elimina el elemento más chico
	}
}
