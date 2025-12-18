package com.java2;

import java.util.Scanner;

public class Nean {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int sum = 0;
		System.out.println("enter a value");
		int num = sc.nextInt();
		int temp = num;
		
		int mul = num * num;
		int r = 0;
		while (mul != 0) {

			r = mul % 10;
			sum = sum + r;
			mul = mul / 10;

		}
		if (sum == temp) {
			System.out.println(temp+"  "+"is neon num");
		} else {
			System.out.println(temp+ "   "+"is not nean num");
		}

	}

}
