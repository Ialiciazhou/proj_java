package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;


/**
 * Classe determinant les mots les plus frequents dans un texte
 */
public class WordCount{
	

	
	/**
	 * charge un fichier ligne par ligne et affiche les 10 mots apparaissant le plus frequemment 
	 * @param ms un multi ensemble
	 * @throws IOException demande de mettre sinon erreur
	 */
	public static void wordcount(MultiSet<String> ms) throws IOException{
		String file = "data/WarAndPeace.txt"; 
		BufferedReader br = new BufferedReader(new FileReader(file)); 
		String line; 
		
		while ((line = br.readLine())!=null) { 
			for (String word : line.split("\\P{L}+")) { 
				if (word.equals("")) continue; // ignore les mots vides 
					 
						ms.add(word); //ajoute le mot dans ms
				} 
			} 
		br.close();
		
		List<String> l = ms.elements();   //liste des elements de ms sans doublon
		
		ms.triList(l);       // tri la liste par frequence decroissante de ms 
		
		for(int i=0;i<10;i++) {
			
				System.out.println(l.get(i));  // affiche les dix premiers mots de l
			
		}
		
	}
}
