package com.excler.firstday.demo;
class Animal {
	void makeSound(){
System.out.println("animal makes aound");
	}
}

public class Override extends Animal{
	
	
	void makeSound() {
		
		System.out.println("overload barks");
		
	}
	public static void main(String[] args) {
		Animal A=new Override ();
		A.makeSound();
		
	}

}
