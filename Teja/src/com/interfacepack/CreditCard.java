package com.interfacepack;

public class CreditCard implements Ecommerce {
	int cvv;
	long cardnum;
	double d;

	public  CreditCard(int d, long l, int i ) {
		this.cvv = i;
		this.cardnum = l;
		this.d = d;
	}

	@Override
	public void PayMent(double amount, long a, int b) {
		System.out.println("step 1!!!!");

		if (validate(a, b)) {
			System.out.println("step 2!!!! ");
			if (amount > 500) {
				d = d + amount;
				System.out.println("your amount is:" + d);
			} else {
				System.out.println("enter the amount above 500 !!!!!!!!");
			}
		} else {
			System.out.println("card invalid details !!!!!!!!!!!!!");
		}

	}

	public boolean validate(long a, int b) {

		if (cardnum == a && cvv == b) {
			return true;
		} else {
			return false;
		}

	}

}
