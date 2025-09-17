package pobj.multiset.test;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.Collection;

import org.junit.Test;

import pobj.multiset.HashMultiSet;
import pobj.multiset.MultiSet;
import pobj.multiset.WordCount;

public class CollectionTest {

	@Test
	public void testImplementsCollection() throws IOException {
		
		HashMultiSet<String> m = new HashMultiSet<>();
		
		assertTrue(m instanceof Collection);
		
		
		
	}
	
}
