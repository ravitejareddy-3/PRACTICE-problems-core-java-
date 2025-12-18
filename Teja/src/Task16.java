
public class Task16 {
	
	static  void veg(String name,int price){
		 System.out.println(name+"is "+price);
		
	}  
	
	static void nonveg(String item ,int cost) {
		System.out.println(item+"is "+cost );
		
	}
	
	public static void main(String[] args) {
		veg("aloo",25);
		veg("gobi",30);
		veg("tomo",20);
		nonveg("chicken",120);
		nonveg("mutton",200);
		nonveg("fish",80);
	}

}
