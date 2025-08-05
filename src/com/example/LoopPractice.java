package com.example;
import java.util.Scanner;
public class LoopPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//for (int i = 1; i <= 5; i++){
		//System.out.println("Number: " + i);
		//}
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number1: ");
		System.out.println("Enter the second number: ");
		int number1 = sc.nextInt();
		int number2 = sc.nextInt();
		for (int i = number1; i <= number2; i++) {
			if (i%2 == 0) {
				System.out.println("Number: " + i + "it is a even number");
			}else {
				System.out.println("Number: " + i + "it is a odd number");
			}
				
			//System.out.println("Number: " + i);
		}

	}

}
