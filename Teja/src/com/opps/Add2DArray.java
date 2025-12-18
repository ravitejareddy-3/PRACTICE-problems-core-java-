package com.opps;
//.Adding two 2D Arrays and storing into another 2D Array..
//
//Input :-                       output:-
//
//1  2        1   2                   2   4
//3  4  +   3   4                  6    8
//5  6                                 5    6


public class Add2DArray {

	public static void main(String[] args) {
		int a1[][]= {{1,2},{3,4},{5,6}};
		int a2[][]= {{2,5},{3,4}};
		int[][] a3 = new int[a1.length][a2.length];
		for(int i=0;i<a1.length;i++) {
			for(int j=0;j<a1[i].length;j++) {
//				
//				if(i<a2.length) {
//					a3[i][j]=a1[i][j]+a2[i][j];
//				}else {
//					a3[i][j]=a1[i][j];
//				}
				int val1=(i<a1.length && j<a1[i].length ? a1[i][j] :0);			
				int val2=(i<a2.length && j<a2[i].length ? a2[i][j] :0);
				a3[i][j]=val1+val2;
			}
		}
		for(int []a4:a3) {
			for(int a5:a4) {
				System.out.print(a5+"  ");
			}
			System.out.println(" ");
		}
		
	}

}
