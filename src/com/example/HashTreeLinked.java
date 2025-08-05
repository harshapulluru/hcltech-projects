package com.example;
import java.util.*;
public class HashTreeLinked {
	public void hashset() {
		HashSet<String> car = new HashSet<>();
		HashSet<String> place = new HashSet<>();
		car.add("light");
		car.add("clutch");
		car.add("break");
		car.add("handbreak");
		place.add("Home");
		place.add("HCL");
		car.addAll(place);
		System.out.println(car);
	}
	public void treeset() {
		TreeSet<String> car = new TreeSet<>(); 
		TreeSet<String> place = new TreeSet<>();
		car.add("light");
		car.add("clutch");
		car.add("break");
		car.add("handbreak");
		place.add("Home");
		place.add("HCL");
		car.addAll(place);
		System.out.println(car);
	}
	public void linkedhashset() {
		LinkedHashSet<String> car = new LinkedHashSet<>(); 
		LinkedHashSet<String> place = new LinkedHashSet<>();
		car.add("light");
		car.add("clutch");
		car.add("break");
		car.add("handbreak");
		place.add("Home");
		place.add("HCL");
		car.addAll(place);
		System.out.println(car);
	}

	public static void main(String[] args) {
		HashTreeLinked alpha = new HashTreeLinked();
		alpha.hashset();
		alpha.treeset();
		alpha.linkedhashset();
		
		//HashSet<String> car = new HashSet<>(); //it gives the output as random
		//HashSet<String> place = new HashSet<>();
		//TreeSet<String> car = new TreeSet<>(); //it does not allows duplicates
		//TreeSet<String> place = new TreeSet<>();
		//LinkedHashSet<String> car = new LinkedHashSet<>(); //it displays the output in the way you given the input
		//LinkedHashSet<String> place = new LinkedHashSet<>();
		/*
		 * car.add("light"); car.add("clutch"); car.add("break"); car.add("handbreak");
		 * System.out.println(car);
		 * 
		 * place.add("Home"); place.add("HCL"); System.out.println(place);
		 * 
		 * 
		 * car.remove("break"); System.out.println(car);
		 * 
		 * car.add("BMW"); System.out.println(car);
		 * 
		 * car.addAll(place); System.out.println(car);
		 * 
		 * System.out.println(car.contains("BMW"));
		 * System.out.println(car.containsAll(place));
		 * System.out.println(car.isEmpty()); System.out.println(car.size());
		 */
	}

}
