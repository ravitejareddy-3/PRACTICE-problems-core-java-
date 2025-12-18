package com.opps;

public class Primeof123 {

	public static void main(String[] args) {

		int a =12345;
		for(int i=0;i<6;i++) {
			int r=a%10;
			int b=a%100;
			if(r%2!=0) {
				System.out.println(r);
				
			}
			System.out.println(" ");
			
			
			a=a/10;
		}
		
	}

}
