package com.opr;

public class GetSet {
	 private String name;
	 private int age;
	 private int batch;
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public int getAge() {
		 return age;
	 }
	 public void setAge(int age) {
		 this.age = age;
	 }
	 public int getBatch() {
		 return batch;
	 }
	 public void setBatch(int batch) {
		 this.batch = batch;
	 }
 void show(String name,int age,int batch) {

	 setName(name);
	 setAge(age);
	 setBatch(batch);
	 

		System.out.println(name);	
		System.out.println(age);
		System.out.println(batch);
 }
 void Update(int age) {

	 setName("virat");
	 setAge(age);
	 setBatch(18);
	 

		System.out.println(name);	
		System.out.println(age);
		System.out.println(batch);
 }

}
