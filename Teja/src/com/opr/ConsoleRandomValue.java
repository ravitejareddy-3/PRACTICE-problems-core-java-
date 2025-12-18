package com.opr;

import java.util.Random;
import java.util.Scanner;

public class ConsoleRandomValue {

	public static void main(String[] args) {
	
		Random sc = new Random();
		
		
		
		int ran=1+sc.nextInt(9);
		System.out.println(ran);
		int i = 0;
		boolean status=true;
		while(i<3) {
			
				System.out.println("eneter a value");
				int num=sc.nextInt();
				while(num!=0) {
					if(num==ran) {
					System.out.println("both are equal"+num);
					
					
					}else if(num<ran) {
						System.out.println("num is to small");
						
					}else {
						System.out.println("num is too big");
						
					}
					
				}
				
			}
				
	}

	private static boolean isequalIgnoreCase(String h) {
		return true;
		
			
		
	}
	
}
