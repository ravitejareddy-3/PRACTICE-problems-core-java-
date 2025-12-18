
public class Bike {
	

	    String model;
	    int c;
	    Bike() {
	        this("Splendor", 100);
	    }
	    Bike(String m, int c) {
	        model = m;
	        c = c;
	    }
	    void show() {
	        System.out.println(model + " - " + c + "cc");
	    }
	    public static void main(String[] args) {
	        Bike b = new Bike();
	        b.show();
	    
	}

}
