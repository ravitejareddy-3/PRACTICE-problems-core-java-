import java.util.Scanner;

public class MinMax {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a valuse");
		int a = sc.nextInt();
		System.out.println("enter a valuse");
		int b = sc.nextInt();
		System.out.println("enter a valuse");
		int c = sc.nextInt();
		int min, middle, max = 0;
		if (a >= b && a >= c) {
			max = a;
			System.out.println(" max valuse a " + max);
			if (c >= b) {
				middle = c;
				min=b;
				System.out.println(" middle valuse a " + middle);
				System.out.println(" middle valuse a " + min);
			} else {
				middle = b;
				min = c;
				System.out.println("middlee valuse a " + middle);
				System.out.println(" min valuse a " + min);
			}
		}

		else if (b >= c && b >= a) {
			max = b;
			System.out.println(" max valuse a " + max);
			if (a >= c) {
				middle = a;
				min=c;
				System.out.println(" middle valuse a " + middle);
				System.out.println(" middle valuse a " + min);
			} else {
				middle = c;
				min = a;
				System.out.println(" middle  valuse a " + middle);
				System.out.println(" min valuse a " + min);
			}
		} else if (c >= a && c >= b) {
			max = c;
			System.out.println(" max valuse a " + max);

			if (a >= b) {
				middle = a;
				min=b;
				System.out.println(" middle valuse a " + middle);
				System.out.println(" min valuse a " + min);
			} else {
				middle = b;
				min = a;
				System.out.println(" middle  valuse a " + middle);
				System.out.println(" min valuse a " + min);
			}
		}
	}
}
