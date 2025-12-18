package com.java2;

import java.util.Scanner;

public class Least {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int num = sc.nextInt();
		int count = 0;
		int r = 0;
		int small=9;
		while (num != 0) {
			r=num%10;
			
			if (r<small) {
				small=r;
			}
			num=num/10;
		}System.out.println(small);
	}
}
