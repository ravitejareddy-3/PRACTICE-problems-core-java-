package com.opps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class PrimeArrays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] n = { 44, 33, 23, 47, 3, 4, 6, 7, 9, 2, 5 };
		//List<Integer> li = new ArrayList<>(Arrays.asList(1,2,3,3,4,5));
		// for (int i:n) {//using for each loop for (int i:n) {
		for (int i = 0; i < n.length; i++) {// using for loop
			if (checkPrime(n[i])) {
				System.out.println(n[i]);

			}
			//li.forEach(System.out::print);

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
