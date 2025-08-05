package com.example;
class Animal{
	void makesound() {
		System.out.println("Sleeping");
  }
}
class Dog extends Animal{
	@Override
	void makesound() {
		System.out.println("Eating");
	}	
}
public class Methodoverriding {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal myanimal = new Animal();
		Animal mydog = new Dog();
		myanimal.makesound();
		mydog.makesound();

	}

}
