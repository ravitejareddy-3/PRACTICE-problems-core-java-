package com.java2;

import java.util.Scanner;

public class Divisible3 {

	public static void main(String[] args) {	
		Scanner sc = new Scanner (System.in) ;
		int count =0;
		System.out.println("enter a num that you wnt to divide ");
		int a = sc.nextInt();
		System.out.println("enter a num limit ");
		int n = sc.nextInt();
		for ( int i=1;i<=n;i++) {
			if (i%a==0) {
				System.out.println(i);
							count++;
				 
			}
		}
		System.out.println("count : "+count);
		
	
		
		
		
		
	
	}

}
