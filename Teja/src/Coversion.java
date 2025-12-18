import java.util.Scanner;
public class Coversion {

	public static void main(String[] args) {
	Scanner sc = new Scanner( System.in);
	System.out.println(" enter a value");
	char ch = sc.next().charAt(0);
	if (Character.isUpperCase(ch)) {
		char  lower= Character.toLowerCase(ch);
		System.out.println(" to lower case "+ lower );
	}
	else if (Character.isLowerCase(ch)) {
		char upper = Character.toUpperCase(ch);
		System.out.println("to upper case "+ upper );
	}
	}

}
