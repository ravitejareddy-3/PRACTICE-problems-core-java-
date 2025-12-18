package com.opps;

public class DupCount {

	public static void main(String[] args) {
		int arr[] = { 2, 2, 1, 2, 4, 5, 6, 1 };
		boolean bb[]=new boolean[arr.length];

		for (int i = 0; i < arr.length; i++) {
			if(bb[i]) {
				continue;
			}
			
			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					
				bb[j]=true;
				} 
			}
			System.out.println(arr[i]+"--->"+count);
			
		}
	}

}
