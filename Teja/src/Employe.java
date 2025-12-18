
public class Employe {
	String name;
	int price ;
	Employe(String name,int price ){
		this.name=name;
		this.price =price;
		
	}
	void display() {
		System.out.println("name of emlpoye :"+name);
		System.out.println("price of jawa"+  "      "     +price);
	}

	public static void main(String[] args) {
		Employe e=new Employe("jawa:",500);
		e.display();
	}

}
