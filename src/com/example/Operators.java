package com.example;
import java.util.Scanner;

public class Operators {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the number: ");
		long num1 = scanner.nextLong();
		System.out.print("Enter the second number: ");
		long num2 = scanner.nextLong();
		long sum = num1 + num2;
		long sub = num1 - num2;
		long mul = num1 * num2;
		long div = num1 / num2;
		System.out.println("Addition " + sum);
		System.out.println("Subtraction " + sub);
		System.out.println("Multiplication " + mul);
		if (num2 != 0) {
			System.out.println("DIvision " + div);
		}else {
			System.out.println("Division cannot divided by zero");
			
		}
		
		scanner.close();
		
			
	}

}

