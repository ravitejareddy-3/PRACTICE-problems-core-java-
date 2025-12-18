package com.java2;

import java.util.Scanner;

public class While {

	public static void main(String[] args) {
		 Scanner sc =new Scanner (System.in);
		 System.out.println(" enter a value");
		 int a= sc.nextInt();
		 int r=0;
		 
		 int count=0;
		 int count1=0;
		 int count2=0;
		 int sum1=0;
		 int sum2=0;
		 
		 while(a!=0) {
			r=a%10;
			count=count+1;
			a=a/10;
			if(r%2==0) {
				count1=count1+1;
				sum1=sum1+r;
			}else {
				count2=count2+1;
				sum2=sum2+r;
				
			}
			
		 }
		 System.out.println(count);
		 System.out.println(count1);
		 System.out.println(count2);
		 System.out.println( "even"+sum1);
		 System.out.println("odd"+sum2);
	}

}
