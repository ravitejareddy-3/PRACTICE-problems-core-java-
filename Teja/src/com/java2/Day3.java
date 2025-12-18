package com.java2;

public class Day3 {
	int age;
	static int count =0;
	{
		count=count+1;
		
	}
	

	public static void main(String[] args) {
		Day3 a1 = new Day3();
		a1.age = 10;
		System.out.println(a1.age);
		Day3 a2 = new Day3();
		a2.age = 20;
		System.out.println(a2.age);
		
	
		
		Day3 a3 = new Day3();
		a3.age = 30;
		System.out.println(a3.age);
		System.out.println(count);
		
	}

}
