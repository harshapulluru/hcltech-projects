package com.example;
import java.util.*;
public class QueueList {

	public static void main(String[] args) {
		Queue<String> name = new ArrayDeque<>();
		name.add("Harsha");
		name.add("Height is 5.7");
		name.add("Weight is 62");
		System.out.println(name);
		String peeked = name.peek();
		System.out.println(peeked);
		int size = name.size();
		System.out.println(size);
		name.remove("Harsha");
		System.out.println(name);
		System.out.println("name");
		System.out.println("name" + name.poll());
		System.out.println(name);
		
	}

}
