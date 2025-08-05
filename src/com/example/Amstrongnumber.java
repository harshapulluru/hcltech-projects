package com.example;
import java.util.Scanner;
	

class Amstrong{
	void number(int num) {
		System.out.println(num);
	}
}
class Amstrongno extends Amstrong{
	@Override
	void number(int num) {
		System.out.println(num);
		int result = 0;
		int number = num;
		int digit = String.valueOf(num).length();
		while (num != 0) {
			int num1 = num % 10;
		    result += Math.pow(num1, digit);
		    num = num/10;
		}
		if (result == number) {
			System.out.println("Yes it is a amstrong number");	
		}
		else {
			System.out.println("It is not a amstrong number");
		}
	}
}

public class Amstrongnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter he number: ");
		int num = sc.nextInt();
		
		Amstrong num3 = new Amstrongno();
		num3.number(num);
	}

}
