import java.util.Scanner;

public class Switchcase {

	void Addition(int a, int b) {
		
		
		System.out.println("addition of two num "+"   "+(a + b));
	}

	void Sub(int a, int b) {
		System.out.println("subtraction oftwo num"+"  "+(a - b));
	}

	void mul(int a, int b) {
		
		System.out.println("subtraction oftwo num"+"    "+(a *b));
	}

	void divi(int a, int b) {
		;
		System.out.println("subtraction oftwo num"+"   "+(a %b));
	}

	public static void main(String[] args) {
		Switchcase s = new Switchcase();
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter value a");
		int a = sc.nextInt();
		System.out.println(" enter value b");
		int b = sc.nextInt();
		

		System.out.println(" 1-->addition ");
		System.out.println("2--->subtraction  ");
		System.out.println(" 3--->multplication ");
		System.out.println("4--->division ");
		System.out.println();
		System.out.println("enter a choice");
		int n = sc.nextInt();
		switch (n) {
		case 1:
			s.Addition(a, b);

			break;
		case 2:
			s.Sub(a, b);
			break;
		case 3:
			s.mul(a, b);
			break;
		case 4:
			s.divi(a, b);
			
			break;
			default :
				System.out.println("invalid ");
		}

	}

}
