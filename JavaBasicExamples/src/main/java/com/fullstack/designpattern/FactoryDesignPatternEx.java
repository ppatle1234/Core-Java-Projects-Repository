package com.fullstack.designpattern;

interface Category {
	
	void print();
}

class Sports implements Category {

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("Sports Item");
	}
	
}

class Electronics implements Category {

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("Electronics Item");
	}
	
}


class HealthCare implements Category {

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("HealthCare Item");
	}	
}

class CategoryFactory {
	
	public Category getCategory(String category) {
		
		if(category == null) {
			return null;
		}
		
		if (category.equals("Sports")) {
			return new Sports();
		}
		
		if (category.equals("Electronics")) {
			return new Electronics();
		}
		
		if (category.equals("HealthCare")) {
			return new HealthCare();
		}
		
		return null;
	}	
}



public class FactoryDesignPatternEx {

	public static void main(String[] args) {
	
		CategoryFactory factory  = new CategoryFactory();
		
		Category category = factory.getCategory("Sports");
		Category category2 = factory.getCategory("Electronics");
				
		category.print();
		category2.print();
	}
}
