import java.util.Scanner;
public class EmployeName {
	static Scanner sc=new Scanner(System.in);
	String EmployeName;
	boolean accesscard;
	boolean bio;
	boolean Blacklisted;
	boolean haspower;
	 void show() {
		 if(accesscard && bio  && !Blacklisted   && haspower) {
			 System.out.println("name of the employe :" +EmployeName);
			System.out.println("access granted");
		 }
		 else {
			 System.out.println("employe details not found");
		 }
				 
	 }
	 

	public static void main(String[] args) {
		EmployeName e = new EmployeName();
		System.out.println("enter name of employe ");
		e.EmployeName =sc.next();
		System.out.println("enter access persmission  of employe ");
		e.accesscard=sc.nextBoolean();
		System.out.println("enter  employe has bio access ");
		e.bio =sc.nextBoolean();
		System.out.println("enter  employe isbalcklisted  ");
		e.Blacklisted=sc.nextBoolean();
		System.out.println("enter employe has poweer ");
		e.haspower= sc.nextBoolean();
		
		e.show();
		
	}

}
