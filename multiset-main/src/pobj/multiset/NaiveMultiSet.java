package pobj.multiset;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;




/**
 * version naive de multi ensemble
 */
public class NaiveMultiSet<T> implements MultiSet<T>{
	private List<T> l;
	int taille =0;
	
	public NaiveMultiSet() {
		l = new ArrayList<T>();
	}

	

	@Override
	public Iterator<T> iterator() {
		return null;
	}

	@Override
	public boolean add(T e, int count) {
		for(int i=0;i<count;i++) {
			l.add(e);
			taille++;
		}
		return true;
	}

	@Override
	public boolean add(T e) {
		l.add(e);
		taille++;
		return true;
	}

	@Override
	public boolean remove(Object e) {
		if(l.contains(e)) {
			l.remove(e);
			taille--;
			return true;
		}
		return false;
	}

	@Override
	public boolean remove(Object e, int count) {
		
		if(l.contains(e)) {
			for(int i=0;i<count;i++) {
				if(l.contains(e)) {
					l.remove(e);
					taille--;
				}
			}
			return true;
		}
		return false;
	}

	@Override
	public int count(T o) {
		int cpt = 0;
		for(int i=0;i<taille;i++) {
			if(l.get(i).equals(o)) {  // == ne marche pas
				cpt++;
			}
		}
		return cpt;
	}

	@Override
	public void clear() {
		l.clear();
		taille = 0;
	}

	@Override
	public int size() {
		return l.size();
	}

	@Override
	public List<T> elements() {
		List<T> list = new ArrayList<T>();
		for(int i=0;i<l.size();i++) {
			if(list.contains(l.get(i)) == false) {
				list.add(l.get(i));
			}
		}
		return list;
	}

	
private class NaiveMultiSetComparator implements Comparator<T>{
		
		@Override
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
		return new NaiveMultiSetComparator();
	}

	
	public void triList(List<T> list) {
		Comparator<T> comp = this.comparator();
		int resultat;
		T elem1;
		T elem2;
		int pos1 = 0; 
		int limit = list.size();
		int i = 0;
		int j = 0;
		int cpt = 0;
		
		while(0<limit){
			while(j<limit) {
				
				if(i == list.size()) {
					break;
				}
				elem1 = list.get(i);
				elem2 = list.get(j);
				
				resultat = comp.compare(elem1,elem2);
				
			
				if(j != i) { //si meme element on passe au suivant
					if(resultat == -1){
						list.set(pos1,elem2);   //change position d elem1 et elem2
						list.set(j,elem1);
					
						pos1 = j;
						i = j;
						cpt ++;
					}
					
				}
				j++;
				
			}
			if(cpt ==0) {
				i++;
				pos1 = i;
				j=i;
				if(i == list.size()) {break;}
			}
			else {
				if(i == list.size()) {break;}
			limit = i;
			
			i = 0;
			j = 0;
			pos1 = 0;
			cpt = 0;
			}
			
		}
	}
	
	
	public T get(int i) {
		return l.get(i);
	}
	
}
