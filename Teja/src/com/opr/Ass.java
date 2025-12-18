package com.opr;

public class Ass {
	static int collegeID;
	static String collegeNAme;
	static String collegeCity;
	
	int studentId;
	String studentName;
	int studentAge;
	
	public static void main(String[] args) {
		System.out.println("Student info 1");
		
		System.out.println("********************************************");
		
		Ass r=new Ass();
		
		r.studentName= "Raviteja";
		r.studentAge=23;
		collegeID= 500;
		collegeNAme="vaagdevi";
		collegeCity="warangal";
		System.out.println("Name="+r.studentName);
		System.out.println("student id"+r.studentId);
		System.out.println("studentAge="+r.studentAge);
		
		
		System.out.println("id of the college="+collegeID);
		System.out.println("Name of the college ="+collegeNAme);
		System.out.println("name of the city="+collegeCity);
		
		System.out.println("********************************************");
		
		System.out.println("student info 2");
		
		
		System.out.println("********************************************");
		
		collegeID=200;
		collegeNAme="guru";
		collegeCity="hyderabad";
		
		System.out.println("id of the college="+collegeID);
		System.out.println("Name of the college ="+collegeNAme);
		System.out.println("name of the city="+collegeCity);
		
		Ass r1=new Ass();
		r1.studentId=423710;
		r1.studentName= "sandeep";
		r1.studentAge=20;
		System.out.println("Name="+r1.studentName);
		System.out.println("student id"+r1.studentId);
		System.out.println("studentAge="+r1.studentAge);
		
		
		
		
		
		
		
	}
}
