package com.opps;

public class Sort1 {

	public static void main(String[] args) {
		int[] num = { 10, 20, 30, 40, 50, 60 };
		int[] output = new int[num.length];

		for (int i = 0; i < num.length; i++) {
			if (i == 0) {
				output[i] = num[i] + num[i + 1];

			} else if (i == num.length - 1) {
				output[i] = num[i] + num[i - 1];
			} else {
				output[i] = num[i] + num[i];
			}
			System.out.print(output[i] + " ");
		}

	}

}
