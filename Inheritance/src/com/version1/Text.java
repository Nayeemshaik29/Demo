package com.version1;

public class Text {

	public static void main(String[] args) {
		Manager obj =  new Manager();
		obj.setId(111);
		obj.setName("Nayeem");
		obj.setSalary(200000.00);
		
		System.out.print(obj.getId()+" "+obj.getName()+" "+obj.getSalary());

	}

}
