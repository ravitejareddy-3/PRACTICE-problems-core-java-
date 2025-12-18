package com.java2;

import java.util.Scanner;

public class Harshed {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter  the range ");
		int num = sc.nextInt();
		int sum =0;
		int temp=num;
		
		while(num!=0) {
		int	r=num%10;
		sum=sum+r;
		num=num/10;
			
		}
		
		
		
		if(temp%sum==0) {
			System.out.println("is an harshed num"+temp);
		}else {
			System.out.println("is not an harshed num"+temp);
		}
	}

}
