package com.firstTen;

public class ReverseNUm {
	public static void main(String[] args) {
		int num = 12345;
		int original = num;
		int reverse =0;
		
		while(num !=0) {
			int digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num / 10;
			
		}
		System.out.println("reverse num : "+reverse);
	}

}
