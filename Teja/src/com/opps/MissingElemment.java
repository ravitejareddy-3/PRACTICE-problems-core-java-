package com.opps;

public class MissingElemment {

	public static void main(String[] args) {

		int[] num = { 1,  2, 3, 4, 6 ,1};
		int n = num.length ;
		int expectedSum = n * (n + 1) / 2;

		//System.out.println(expectedSum );
		int actualsum = 0;
		int dup = 0;
		for (int k = 0; k < num.length; k++) {
			for (int j = k + 1; j < num.length; j++) {
				if (num[k] == num[j]) {
					dup = num[k];
					
					System.out.println("duploicate value"+"  "+dup);
					break;
				}
			}
		}
		for (int i = 0; i < num.length; i++) {
			actualsum = actualsum + num[i];

		}

		int newnum = actualsum - dup;
		// System.out.println(newnum);
		int miss = expectedSum  - newnum;
		System.out.println(miss);
	}

}
