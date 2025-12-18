package com.opps;
//Create a base class named Employee with the following:
//Private fields:
//name (String),id (int),salary (double)
//Public getter and setter methods for all the fields to ensure encapsulation.
//A method displayInfo() that prints the employee's name, ID, and salary.
//2. Create a derived class named Manager that:
//Inherits from Employee 
//3. In the main() method:
//Create an object of the Employee gnmclass and set its values using the setter methods.



class Getsetinherit {
	private String name;
	private 	int id;
	private double salary;
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setId(int id) {
		this.id=id;
	}
	public int  getId() {
		return id;
	}
	public void setSalary(double id) {
		this.salary=salary;
	}
	public double  getSalaray() {
		return salary;
	}
	void display() {
		System.out.println("name of a employe"+"   "+getName());
		System.out.println("id  of a employe"+"    "+getId());
		System.out.println("salary of a employe"+"    "+getSalaray());
	}
	
}

public class Getset extends Getsetinherit {
	public static void main(String args[]) {
	Getset v = new Getset();

	v.setName("virat");
	v.setId(18);
	v.setSalary(678900.098);
	v.display();
	}

}
