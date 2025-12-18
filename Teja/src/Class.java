
public class Class {

	public static void main(String[] args) {
		int num=274;
		int tens =num/10;
		int hun=num/100;
		int  result = num-hun*100;
		int result2=tens-hun*10;
		System.out.println(result-result2*10);

	}

}
