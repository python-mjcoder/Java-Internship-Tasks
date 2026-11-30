package com.internship;

abstract class Car{
	String name = "raj";
	abstract void start();
}

class Honda extends Car{
	public void start() {
		System.out.println("car started successfully");
	}
}

public class Practice {
    public static void main(String[] args) {
    	Car c1 = new Honda() ;
    	c1.start();	
    	System.out.println(c1.name);
    	

    }
}

		
	


