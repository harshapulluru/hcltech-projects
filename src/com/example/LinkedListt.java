package com.example;
import java.util.*;

public class LinkedListt {

	public static void main(String[] args) {
		List<String> linke = new LinkedList<>();
		
		linke.add("LOL");
		linke.add("ODC");
		linke.add(0,"HCL");
		
		System.out.println("Linked List: "+linke);
		
		linke.remove(0);
		linke.remove("ODC");
		
		System.out.println("Updated Linked List: "+linke);
		
		linke.add("POP");
		linke.add("YOU");
		System.out.println("Updated Linked List: "+linke);

		linke.set(1, "NULL");
		System.out.println("Updated Linked List: "+linke);

		System.out.println(linke.get(2));
		System.out.println(linke.isEmpty());
		System.out.println(linke.contains("YOU"));
		

	}

}
