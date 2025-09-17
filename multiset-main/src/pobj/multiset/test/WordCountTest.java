package pobj.multiset.test;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.Collection;

import org.junit.Test;

import pobj.multiset.HashMultiSet;
import pobj.multiset.MultiSet;
import pobj.multiset.NaiveMultiSet;
import pobj.multiset.WordCount;
import pobj.util.Chrono;

public class WordCountTest{

	@Test
	public void testImplementsCollection() throws IOException {
	
		//test wordcount
		HashMultiSet<String> ms = new HashMultiSet<String>();
		NaiveMultiSet<String> mn = new NaiveMultiSet<String>();
		Chrono chrono1 = new Chrono();
		WordCount.wordcount(ms);
		System.out.println( "\nchrono hashmultiset : ");
		chrono1.stop();
		
		
		
		
		Chrono chrono2 = new Chrono();
		WordCount.wordcount(mn);
		
		System.out.println( "\nchrono naivemultiset : ");
		chrono2.stop();
		
		
		  
		
	
	}
	
}
