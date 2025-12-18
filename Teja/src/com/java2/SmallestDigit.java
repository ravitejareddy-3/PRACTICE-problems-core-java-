package com.java2;

import java.util.Scanner;

public class SmallestDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int num = sc.nextInt();
		int count = 0;
		int r = 0;
		while (num != 0) {
			r = num % 10;
			if (r == 0) {
				count = count + 1;
			}

			num = num / 10;
		}
		System.out.println(count);
	}

}
