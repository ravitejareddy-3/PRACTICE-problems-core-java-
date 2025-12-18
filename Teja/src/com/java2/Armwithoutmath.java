package com.java2;

import java.util.Scanner;

public class Armwithoutmath {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum = 0;
		System.out.println("enter a value");
		int temp=sc.nextInt();
		int num=temp;
		while (temp != 0) {
			int r = temp % 10;
			sum = sum + r*r*r;
			temp = temp / 10;
		}
		if (sum ==num) {
			System.out.println("is an armstrong " + sum);

		} else {
			System.out.println("is not an armstring "+sum);
		}
	}

}
