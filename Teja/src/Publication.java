
public class Publication {
	String title;
	Publication (){
		
	}
	Publication ( String title){
		this.title= title;
		System.out.println("name if the title");
		
	}  
	class Book  extends Publication {
		String author;
		Book(){
			
		}
		Book (String title ,String author){
			super(title);
			this.author=author;
			System.out.println("name of the auhtor ");
			
		}
	}
	class Ebook extends Book {
		double price  ;
		Ebook(){
			
		}
		Ebook (String title,String author,double price  ){
			super(title,author );
			this.price = price ;
		System.out.println("price of the book ");
		}
	}
	
public class Test{
	public static void main(String[] args) {
	
	
	}

}
}
