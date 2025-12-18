
public class W3schools {

	public static void main(String[] args) {
	int res =sum(999);
	System.out.println(res);
	}
	public static int  sum(int k) {
		if (k>0) {
			return k +sum(k-1);
		}
		else {
			return 0;
		}
	}

	}


