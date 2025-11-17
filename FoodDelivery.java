package com.codegnan.toStringandequals;

public class FoodDelivery {

	public static void main(String[] args) {
		/*FoodItem f1=new Pizza("FarmHouse",300,"Large");
		f1.display();
		System.out.println(f1.getCategory());
		System.out.println(f1.getPreoerationTime());
		System.out.println(f1.CalculateTotalPrice())*/
		
		FoodItem[] items=new FoodItem[6];
		items[0]=new Pizza("FarmHouse", 300, "large");
		items[1]=new ChickenBurger("Grilled Chicken Burger",180);
		items[2]=new CoolDrink("pespi",50);
		items[3]=new Pizza("Panner Tikka", 280, "medium");
		items[4]=new ChickenBurger("Zinger Burger", 200);
		items[5]=new CoolDrink("Sprite", 60);
			
			
			for(int i=0;i<items.length; i++) {
				items[i].display();
				System.out.println("Category : "+ items[i].getCategory());
				System.out.println("Preparation Time : "+items[i].getPreperationTime());
				System.out.println("Total Price : "+ items[i].getCalculateTotalPrice());
				System.out.println("=============================");
				System.out.println();
				
			}

		
		}
		
	}


