import java.util.Scanner;

public class NumberCheckerr {
	int a;

	 public  NumberCheckerr( int a) {
		this.a=a;
	}
	 public String check() {
		 return(a%2==0)?"even ":"odd";
	 }

	public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    
    System.out.println("enter a number  "); 
    int a = sc.nextInt();
    NumberCheckerr v = new NumberCheckerr(a);
    System.out.println(a +"    is"+ "     "+v.check());
    sc.close();
	}
}