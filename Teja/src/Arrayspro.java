
public class Arrayspro {

	public static void main(String[] args) {
		int[][] arr = new int[3][3];
		int max=0;
		arr[0][0] = 2;
		arr[0][1] = 5;
		arr[0][2] = 7;
		arr[1][0] = 9;
		arr[1][1] = 6;
		arr[1][2] = 2;
		arr[2][0] = 3;
		arr[2][1] = 5;
		arr[2][2] = 7;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				
				System.out.print(arr[j][i]+" ");
			}
			System.out.println();
		}
		
	}

}
