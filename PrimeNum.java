package com.internship;

public class PrimeNum {
	
	public static void main(String[] args) {
		
		int num = -23;
		boolean isPrime = true;
		
		if(num <= 2) {
			isPrime = false;
		}
			
		else {
			
			for(int i=2; i <= num/2; i++){
				if(num % i == 0) {
					isPrime = false;
					break;
					
				}
				
			}
			
		}
		if(isPrime) {
			System.out.println(num + " is prime number");
		}
		else {
			System.out.println(num + " is not prime number");
		}
		
	}

}
