package com.java2;

class Sample {

	int data;

	Sample() {
		data = 5;
	}

	Sample(Sample s) {
		this.data = s.data + 5;

	}
}

	public class Test {
		public static void main(String[] args) {
			Sample s1 = new Sample();
			Sample s2 = new Sample(s1);
			System.out.println(s2.data);

		}

	}

