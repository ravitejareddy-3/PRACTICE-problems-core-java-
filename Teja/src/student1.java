
public class student1 {
	String name;
	student1(){
		name="ravi teja";
	}
	void show() {
		//name="ravi";
		System.out.println("name of the student :"+name);
	}

	public static void main(String[] args) {
		student1 s=new student1();
		s.show();
	}

}
