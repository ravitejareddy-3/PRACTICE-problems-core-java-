package com.java2;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int num = sc.nextInt();
		for (int i = num; i < 1000; i++) {
			String count = Integer.toString(i);
			int digit = count.length();
			int temp =i;
			int sum = 0;

			while (temp != 0) {
				int r = temp % 10;
				sum = (int) (sum +  Math.pow(r, digit));
				temp = temp / 10;
			}
			if (sum == i) {
				System.out.println("is an armstrong " + i);

			} 
		}
	}

}
