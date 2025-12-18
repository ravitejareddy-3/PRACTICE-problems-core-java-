import java.util.Scanner;
public class FamilyMembers {
	static Scanner sc= new Scanner(System.in);
	String name;
	String relation ;
	int age;
	FamilyMembers(String name,String relation, int age){
	
	this.name =name;
	this.relation=relation;
	this.age =age;
	
	}
	void show() {
	System.out.println("name of a person:"+name);
	System.out.println("name of a relation :"+relation);
	System.out.println("age of perosn :"+age);
	
	}
	

	public static void main(String[] args) {
		System.out.println("details of family 1");
		System.out.println("****************************");
		 System.out.println("enter1 persons name :");
		 String name1=sc.next();
		 System.out.println("enter1 persons relation :");
		 String relation1= sc.next();
		 System.out.println("enter1 persons age :");
		 int age1 =sc.nextInt();
		 sc.nextLine();
		 System.out.println("details of family 2");
		 System.out.println("****************************");
		 System.out.println("enter2 persons name :");
		 String name2=sc.next();
		 System.out.println("enter2 persons relation :");
		 String relation2= sc.next();
		 System.out.println("enter2 persons age :");
		 int age2 =sc.nextInt();
		 FamilyMembers f1 = new FamilyMembers(name1,relation1,age1);
		 FamilyMembers f2 = new FamilyMembers(name2,relation2,age2);
		 f1.show();
		 f2.show();
		 
	}

}
