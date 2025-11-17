package com.codegnan.toStringandequals;

public class Pizza extends FoodItem {
	String size;
	
	public Pizza(String name,double baseprice,String size){
		super(name,baseprice);
		this.size = size;
	}

	@Override
	public double getCalculateTotalPrice() {
		double extraCharge=0;
		if(size!=null) {
			switch(size.toLowerCase()) {
			case "small":{
				extraCharge=50;
				break;
			}
			case "medium":{
				extraCharge=100;
				break;
			}
			case "large":{
				extraCharge=200;
				break;
			}
			default: {
				extraCharge=0;
				break;
			}
			}
		}
		return baseprice+extraCharge;
	}

		
	

	@Override
	public String getCategory() {
		return "veg";

	}

	@Override
	public int getPreperationTime() {
		int time=20;
		if(size!=null) {
			switch(size.toLowerCase()) {
			case"small":{
				time=15;
				break;
			}
			case"medium":{
				time=22;
				break;
			}
			case "large":{
				time=25;
				break;
			
			}
			default:{
				time=20;
				break;
			}
		}
	}
		return time;
  }
}