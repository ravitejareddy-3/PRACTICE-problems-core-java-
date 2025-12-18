
public class Student {
	String StuName;
	String Course;
	int RollNum;
	Student (){
		this("nag","java");
		System.out.println("no arg cosntructor called ");
	}
	Student(String StuName, String Course){
		this ( StuName,Course,33);
		System.out.println("two arg con called ");
//		this.StuName=StuName;
//		this.Course=Course;
//		
	}
	Student(String StuName, String Course,int RollNum){
		this.StuName=StuName;
		this.Course=Course;
		this.RollNum=RollNum;
		System.out.println("4  arg con called ");
		
	}
	void show() {
		System.out.println("name of persson "+"  "+ StuName);
		System.out.println("name of course "+"  "+ Course);
		System.out.println("name of rollnum "+"  "+ RollNum);
	}
	
	
	public static void main(String[] args) {
		Student s= new Student();
		Student s1= new Student ("sandeep ","java",112);
		s1.show();
		s.show();
		}

}
