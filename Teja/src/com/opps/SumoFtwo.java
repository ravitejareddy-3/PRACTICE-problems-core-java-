package com.opps;

public class SumoFtwo {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = arr.length - 1; j >= i; j--) {
				int min = arr[i];
				int max = arr[j];
				if (min + max == 9) {

					System.out.println(max + "  " + min);
				}
			}
		}
	}

}
