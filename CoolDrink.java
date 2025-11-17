package com.codegnan.toStringandequals;

public class CoolDrink extends FoodItem{

	public CoolDrink(String name, double baseprice) {
		super(name, baseprice);
		
	}

	@Override
	public double getCalculateTotalPrice() {
		return baseprice;
	}

	@Override
	public String getCategory() {
		
		return "Beverage";
	}

	@Override
	public int getPreperationTime() {
		
		return 2;
	}
	

}
