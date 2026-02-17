package application;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Operacoes {
	public static void main(String [] args) {
		Set<Integer> a = new TreeSet<>(Arrays.asList(0, 2, 4, 6, 8, 10));
		Set<Integer> b = new TreeSet <>(Arrays.asList(0, 1, 3, 5, 7, 9));
	
		
		// union
		Set<Integer> c = new TreeSet<>(a); // criei uma novo set, o qual chamei de C, ele recebe a uniao de A + B
		c.addAll(b);
		System.out.println(c);
		
		// intersection
		Set<Integer>  d = new TreeSet<>(a);
		d.retainAll(b);
		System.out.println(d);
		
		//difference		
		Set<Integer> e = new TreeSet<>(a);
		e.containsAll(b);
		System.out.println(e);
	}
}
