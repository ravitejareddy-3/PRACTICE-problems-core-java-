package com.java2;

import java.util.Scanner;

public class Spy {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter  the range ");
		int num = sc.nextInt();
		int sum = 0;
		int temp = num;
		int mul = 1;
		int r = 0;
		
		while (num != 0) {
			r = num % 10;
			sum =sum+ r;
			
			mul=mul*r;
			num = num / 10;

		}
		if (sum == mul) {
			System.out.println("is spy num");

		} else {
			System.out.println("is not  spy num");
		}
	}

}
