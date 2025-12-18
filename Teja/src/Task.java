
public class Task {
	static int   maths(){
		return 80;
	}
	static int physics() {
		return 75;
		
	}
	 public int english() {
		return 65;
	}
	 public int social() {
		 return 88;
	 }

	public static void main(String[] args) {
		Task t=new Task();
		
		System.out.println(t.english());
		System.out.println(maths());
		System.out.println(physics());
		System.out.println(t.social());
		
	}

}
