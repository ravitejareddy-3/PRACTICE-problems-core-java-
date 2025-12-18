import java.util.Scanner;
public class Car {
	static  String brand;
	static String   model;
	static int year;
	static  String color;
	static double engCapacity;
	static boolean isElectric;
	 static  Scanner sc=new Scanner(System.in);
	
	Car(String brand,String   model,int year,String color,double engCapacity,boolean isElectric){
		this.brand= brand;
		  this.model= model;
	this.year= year;
		this.color= color;
	this.engCapacity=engCapacity;
		this.isElectric= isElectric;
	}
	void display() {
		System.out.println("car brand :"+brand);
		System.out.println("model of a car:"+model);
		System.out.println("model year :"+year);
		System.out.println("color of a carn:"+color );
		System.out.println("capacity of a car :"+ engCapacity);
		System.out.println("is electric car :"+isElectric );
		
	}
	public static void main(String[] args) {
		System.out.println("enetr car brand  ");
		String brand =sc.next();
		System.out.println("enetr car model  ");
		String moedl =sc.next();
		System.out.println("enetr car year ");
		int  year=sc.nextInt();
		System.out.println("enetr car color   ");
		String color =sc.next();
		System.out.println("enetr car engcapacity  ");
		double engCapacity=sc.nextDouble();
		System.out.println("enetr car iselectric  ");
		boolean isElectric =sc.hasNext();
		Car c = new Car(brand ,model,year,color ,engCapacity,isElectric);
	 c.display();
	 
	
	
		
		

	}

}
