package com.firstTen;

public class FibonnacciNumber {
	public static void main(String[] args) {
		int n = 10;
		
		int first = 0;
		int second = 1;
		System.out.print("Fibonacci Number: ");
		
		for(int i = 1; i <= n; i++) {
			System.out.print(first + " ");
			int third = first + second;
			first = second;
			second = third;
		}
		
			
			
			
		}
		
	}


