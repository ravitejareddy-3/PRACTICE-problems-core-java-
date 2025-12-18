
public class Calling {
	String name;
	Calling ( String name){
		this.name=name;
	}
	Calling ( Calling  j){
		name=j.name;
	}
	void show() {
		System.out.println("name of student "+name );
	}
	
	

	public static void main(String[] args) {
		Calling c= new Calling  ("teja");
		Calling c1= new Calling  (c);
		c.show();
		c1.show();
		
		
		
		

	}

}
