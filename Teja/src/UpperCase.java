import java.util.Scanner;
public class UpperCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner ( System.in);
		System.out.println(" enter a values");
		char ch= sc.next().charAt(0);
		if (ch >='A'&& ch <='Z' ) {
		 ch = (char)( ch+32);
		 System.out.println("upper case of  a values :"+ch);
		
		}
		else  if (ch >= 'a'&& ch<='z') {
			ch = (char)(ch-32);
			System.out.println(" lower case of value:"+ch);
		}
		else {
				System.err.println("alphabet not found ");
			}
		
	}

}
