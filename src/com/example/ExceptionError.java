package com.example;

public class ExceptionError {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Exception handling with arthimetic
            /*try {
            int result = 10 / 0; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e);*/
//Exception handling with array
			/*
			 * int arr[] = {1,2,3}; try { System.out.println(arr[4]);
			 * 
			 * } catch (Exception e) { System.out.println("Exception is "+ e); }
			 */
// error handling
		try {
			int a = 10;
			int b = 0;
			int c = a/b;
			System.out.println(c);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
    }

}
