package com.opps;

public class ArrayRotation {

	public static void main(String[] args) {

		int[][] arr = { { 1, 2 }, { 3, 4 } };
		int[][] a1 = new int[arr.length][arr.length];
		int k = arr.length - 1;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {

				a1[j][k] = arr[i][j];

			}
			k--;

		}

		for (int[] a : a1) {
			for (int a2 : a) {
				System.out.print(a2 + " ");
			}
			System.out.println();
		}

	}

}
