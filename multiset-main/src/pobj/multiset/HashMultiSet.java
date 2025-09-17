package pobj.multiset;

import java.util.Collection;
import java.util.Comparator;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.List;

/**
 * Classe concrete de l'interface MultiSet
 */
public class HashMultiSet<T> extends AbstractCollection<T> implements MultiSet<T>{
	
	private HashMap<T,Integer> h;
	/** hashmap associant un element apparaissant au moins une fois dans le multi ensemble*/
	private int taille = 0;
    /** taille del hashmap */
	
	/**
	 * Constructeur d'un hashMultiSet vide
	 */
	public HashMultiSet(){
		h = new HashMap<T,Integer>();
	}
	
	/**
	 * Constructeur d'un hasMultiSet a partir d'une collection 
	 * @param c une Collection a copie
	 */
	public HashMultiSet (Collection<T> c) {
		h =  new HashMap<T,Integer>();
		for(T t : c) {
			this.add(t);
			this.taille ++;
		}
	}
	
	/**
	 * ajoute count elements a l hashmap
	 * @param e l element a ajouter
	 * @param count le nombre d'elements e a ajoute
	 * @return true si e a ete ajoute
	 */
	@Override
	public boolean add(T e, int count) {
		if (count == 0) {
			return false;
		}
		if (h.containsKey(e)){
			h.replace(e,h.get(e)+count);
			this.taille += count;
			return true;
		}
		h.put(e, count);
		this.taille += count;
		return true;
	}
	
	/**
	 * ajoute l element e  a l hashMap
	 * @param e l'element a ajouter 
	 * @return true si e a ete ajoue
	 */
	@Override
	public boolean add(T e) {
		return this.add(e,1);
	}
	
	/**
	 * retire l'element e a l hashmap
	 * @param e l'element a enlever
	 * @return true si e a pu etre enlever sinon false  
	 */
	@Override
	@SuppressWarnings("unchecked")
	public boolean remove(Object e) {
		if (h.containsKey(e)) {
			h.replace((T) e, h.get(e)-1);
			this.taille --;
			return true;
		}
		return false; //si pas dans h
	}
	
	
	
	/**
	 * retire count occurence de l'element e a l hashmap
	 * @param e l'element a enlever
	 * @param count nombre d occurence e a enlever
	 * @return true si e a pu etre enlever sinon false  
	 */
	@Override
	@SuppressWarnings("unchecked")
	public boolean remove(Object e, int count) {
			if( h.containsKey(e)) {
				h.replace((T) e, h.get(e)-count);
				this.taille -= count;
				return true;
			}
			return false;
	}
	
	/**
	 *  compte le nombre d'occurence de o
	 * @param o la cle a chercher
	 * @return return le nombre d'occurence de o sinon 0
	 */
	@Override
	public int count(T o) {
		if(h.containsKey(o)){
			return h.get(o);
		}
		return 0; // pas dans h
	}
	
	/**
	 * vide la hashmap
	 * @return un nouveau hashmap vide 
	 */
	@Override
	public void clear() {
		h = new HashMap<T,Integer>();
		taille = 0;
	}	
	
	/**
	 * retourne le nombre d elements
	 * @return la taille de hashmap
	 */
	@Override
	public int size() {
		return this.taille;
	}
	
	/**
	 *  permet d avoir la ieme cle dans la hashmap
	 * @param i la ieme cle 
	 * @return la cle a la position i dans hashmap
	 */
	public T getKey(int i) {
		Set<T> s = h.keySet();
		int cpt = 0;
		for(T t : s) {
			if(cpt == i) {
				return t;
			}
			cpt++;
		}
		return null;
	}
	
	/**
	 *  Classe interne a HashMultiSet implementant iterateur
	 */
	private class HashMultiSetIterator implements Iterator<T>{
		

		private T k = getKey(0); // la cle a laquelle on est
		private int i = 0; // l element i de la hashmap
		private int cpt = count(k);  //reste cpt  elements k 
		private int nk = 0;   //la nk ieme clede hashmap
		
		
		@Override
		public boolean hasNext() {
			return i<taille;
		}
		
		@Override
		public T next() {
			if(hasNext()) {
				if(cpt >0) {
				cpt--;
				i++;
				return k;
				}
				nk++;
				k = getKey(nk);
				cpt = count(k);
				i++;
				cpt--;
				return k;
			}
			return null;
		}
		
	}
	
	/**
	 * retourne l iterateur de la classe 
	 */
	public Iterator<T> iterator(){
		return new HashMultiSetIterator();
	}
	
	/**
	 * retourne la liste des cles de la hashmap
	 */
	public List<T> elements(){
		List<T> t = new ArrayList<T>();
		Set<T> s = h.keySet();  //ensemble des cles de h
	    
		for(T elem : s) {
			t.add(elem);
		}
		return t;
	}
	

	
	private class HashMultiSetComparator implements Comparator<T>{
		
		@Override
		/**
		 * compare l egalite entre deux elements  
		 * @param o1 l element 1 a comparer
		 * @param o2 l element 2 a comparer 
		 * @return -1 si o2 plus grand,0 si o2 egal a o1, 1 si o1 plus grand 
		 */
		public int compare(T o1, T o2) {
			if(count(o1) < count(o2)) {
				return -1;  // si o2 a le plus d'occurences
			}
			if(count(o1) == count(o2)) {
				return 0;  // si egaux
			}
			return 1;    // si o1 a le plus d'occurences
			
		}
	}
	
	public Comparator<T> comparator(){
		return new HashMultiSetComparator();
	}

	/**
	 * Permet de trier dans l'ordre decroissant la liste l en fonction des nombres d'occurences des elements de l dans la hashmap
	 * @param l la liste a trier
	 */
	public void triList(List<T> l) {
		Comparator<T> comp = this.comparator();
		int resultat;
		T elem1;
		T elem2;
		int pos1 = 0; 
		int limit = l.size();
		int i = 0;
		int j = 0;
		
		while(0<limit){
			while(j<limit) {
				
				elem1 = l.get(i);
				elem2 = l.get(j);
			
				resultat = comp.compare(elem1,elem2);
				if(j != i) { //si meme element on passe au suivant
					if(resultat == -1){
						l.set(pos1,elem2);   //change position d elem1 et elem2
						l.set(j,elem1);
						pos1 = j;
						i = j;
					}
					
				}
				j++;
				
			}
			limit = i;
			i = 0;
			j = 0;
			pos1 = 0;
		}
	}
	
}
