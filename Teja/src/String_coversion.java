import java.util.Scanner;

public class String_coversion {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a string values ");
		String name = sc.next();
		String name1 = "";
		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				name1 += (char) (ch + 32);

			} else if (ch >= 'a' && ch <= 'z') {
				name1 += (char) (ch - 32);
			} else {
				name1 += ch;
			}

		}
		System.out.println("coverted values :" + name1);
	}

}
