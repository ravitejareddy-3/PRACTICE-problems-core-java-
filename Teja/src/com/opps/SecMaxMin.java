package com.opps;

public class SecMaxMin {

	public static void main(String[] args) {
		int []arr= {6,1,6,4,5,3};
		int max=arr[0];
		int secmax=Integer.MIN_VALUE;
		
		for ( int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
				
			}
			
		}
		//System.out.println(max);
		for ( int i=0;i<arr.length;i++) {
			if(arr[i]>secmax &&arr[i]!=max) {
				secmax=arr[i];
				
				
			}
			
		}
		System.out.println("sec of max "+secmax);
	}

}
