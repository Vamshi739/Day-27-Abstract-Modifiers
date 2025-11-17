package com.codegnan.toStringandequals;

public abstract class FoodItem {
	
	String name;
	double baseprice;
	public FoodItem(String name, double baseprice) {
		super();
		this.name = name;
		this.baseprice = baseprice;
	}
	public abstract double getCalculateTotalPrice();
	public abstract String getCategory();
	public abstract int getPreperationTime();
	public void display() {
		System.out.println("Food Item :" + name);
		System.out.println("Base Price :" + baseprice);
	}
	

}
