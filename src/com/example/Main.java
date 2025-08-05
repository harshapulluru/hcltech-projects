package com.example;

import java.util.Scanner;

public class Main {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		Encapsulation obj = new Encapsulation();
		System.out.println("Enter the name: ");
		String name = sc.nextLine();
		
		obj.setName(name);
		System.out.println("Enter the age: ");
		int age = sc.nextInt();
		obj.setAge(age);
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		sc.close();
	}

}
