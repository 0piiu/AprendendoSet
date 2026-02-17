package application;

import java.util.Set;
import java.util.TreeSet;

public class Project {
	public static void main(String [] args) {
		Set<Integer> set = new TreeSet<>(); // HashSet, nao ordena, porem ele e o mais rapido! 
										// TreeSet, ordena os elementos, seja por ordem numerica ou alfabetica, ele e o mais lento
									   // LinkedHashSet, ordena da forma como os elementos foram inseridos, ele fica no meio termo do TreeSet e HashSet 
		set.add(3);
		set.add(1);
		set.add(2);
		 
		set.removeIf(x -> x > 2);
		
		//System.out.println(set.contains("Notebook"));
		
		for(Number item: set) {
			System.out.println(item);
		}
	}			
}
