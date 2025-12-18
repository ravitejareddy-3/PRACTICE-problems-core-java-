
public class Person {
	int age;
	String name;
	Person (){
		
		name="unkown";
		age=0;
		
		
	}
	Person (int age,String name){
		this.age=age;
		this.name =name;
		
		
	}
	void display () {
		System.out.println("age of perosn :"+age);
		System.out.println("namw of person :"+name );
	}

	public static void main(String[] args) {
	Person p1=new Person ();
	p1.display();
	Person p2=new Person (23,"teja");
	p2.display();
	

	}

}
