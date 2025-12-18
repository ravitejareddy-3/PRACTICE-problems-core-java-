package com.java2;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("  eneter  the range ");
		int n = sc.nextInt();
		System.out.println("enter count you want  ");
		int n1 = sc.nextInt();
		int count = 0;

		for (int i = 1; i <= n; i++) {
			if (checkPrime(i)) {
			
				count++;
				if (count <= n1) {
					System.out.print(i + " ");
					System.out.println();
				}if (count == n1) {
					System.out.println(i + " is  "+n1+"th values");
				}
			}

		}

	}

	static boolean checkPrime(int n) {
		boolean status = true;
		if ((n == 0) || (n == 1)) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return status;

	}
}
