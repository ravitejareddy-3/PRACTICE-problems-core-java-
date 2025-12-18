package com.opr;

public class Day21 {
	Integer empno =33;
	String ename = "Dhasharad";
	Integer salary = 5000;
	String  Hire_date  = "22dec2025";
	Integer experience  =3;
	{
	Integer annual_salary=salary*12;
	Integer bonus=(annual_salary)/10;
	Integer total_earning  =(annual_salary +bonus);
	System.out.println(   annual_salary);
	System.out.println(bonus);
	System.out.println(total_earning);
	}
   
    	
   
	public static void main(String[] args) {
		Day21 d=new Day21();
		
		
	}

}
