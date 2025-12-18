
public class Lab22 {
	static String companyName() {
	
	return "audi";
		
	}
	static String entrance  () {
		return "welcome ";
		
	} 
	static int dailyrate ( ) {
		return 1500;
		
	}
	static int insurance () {
		return 500;
		
	}
	static int perday( ) {
		return 2000 ;
		
	}
	static  int total_price (int days ) {
		return days*1500;
	}
	
	

	public static void main(String[] args) {
		System.out.println(" *****************car rental details************************");
		System.out.println("companyname:"+"   "+   companyName());
		System.out.println("greeting:"+"    "+entrance() );
		System.out.println("dailyprice:"+"    "+dailyrate());
		System.out.println("insurance policy:"+"     "+insurance ());
		System.out.println("cost perday: "+"    "+perday());
		System.out.println("total price for rent:"+"   "+(total_price(9)+ insurance ()));

	}

}
