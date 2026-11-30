package com.internship;

public class factorial {
	
	void fact(int n) {
		
		int factorial = 1;
		
		for(int i=1; i <= n; i++) {
			factorial *= i;
		}
		System.out.println("factorial : "+factorial);
	}
	
	public static void main(String[] args) {
		
		factorial f1 = new factorial();
		f1.fact(10);
		
	}

}
