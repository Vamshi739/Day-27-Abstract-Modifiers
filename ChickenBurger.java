package com.codegnan.toStringandequals;

public class ChickenBurger extends FoodItem {
	final double deliveryCharge=70;
			public ChickenBurger(String name,double baseprice) {
		super(name,baseprice);
	}
			@Override
			public double getCalculateTotalPrice() {
				return baseprice+deliveryCharge;
			}
			@Override
			public String getCategory() {
				
				return "Non-veg";
			}
			@Override
			public int getPreperationTime() {
				
				return 15;
			}
	

}
