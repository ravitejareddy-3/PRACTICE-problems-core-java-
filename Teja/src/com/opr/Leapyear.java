package com.opr;

import java.util.Scanner;

public class Leapyear {
//	public Leapyear(int year) {
//		// TODO Auto-generated constructor stub
//	}

	boolean Leapyear(int year){
		if(year%4==0 && year%100!=0 || year%400==0) {
			return true;
		}else {
			return false;
		}
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter year");
		int year= sc.nextInt();
		Leapyear l= new Leapyear();
		if (l.Leapyear(year)) {
			System.out.println(l.Leapyear(year)+" "+year);
		}else {
			System.out.println(l.Leapyear(year)+" "+ year);
		}
		
		
		}

}
