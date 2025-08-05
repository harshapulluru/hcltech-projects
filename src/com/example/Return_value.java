package com.example;


public class Return_value {
	public int add(int a, int b) {
		return a+b;	
	}
	public int max(int a, int b) {
		if (a>b) {
			return a;
			
		}else {
			return b;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Return_value calc = new Return_value();

        int sum = calc.add(10, 20);
        System.out.println("Sum: " + sum);
        int lar = calc.max(20, 5);
        System.out.println("Maximum: " + lar);

		
		

	}

}
