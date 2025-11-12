package com.fullstack.oopsconcept;

class RBIBank {
	
	int rateOfInterest() {		
		return 0;
	}
	
}

class SBIBank extends RBIBank {
	
	@Override
	int rateOfInterest() {
		// TODO Auto-generated method stub
		return 7;
	}
}

class CBIBank extends RBIBank {
	
	@Override
	int rateOfInterest() {
		// TODO Auto-generated method stub
		return 9;
	}
}

class ICICIBank extends RBIBank {
	
	@Override
	int rateOfInterest() {
		// TODO Auto-generated method stub
		return 11;
	}
}

class HdfcBank extends RBIBank {
	
	@Override
	int rateOfInterest() {
		// TODO Auto-generated method stub
		return 10;
	}
}


public class HierarchicalInheritance {
	
	public static void main(String[] args) {
		
		
		RBIBank sbiBank = new SBIBank();
		RBIBank cbiBank = new CBIBank();
		RBIBank iciciBank = new ICICIBank();
		RBIBank hdfcBank = new HdfcBank();
		
		System.out.println("\n SBIBank : "+ sbiBank.rateOfInterest() +"\n CBIBank : "+ cbiBank.rateOfInterest() +
				"\n ICICIBank : "+ iciciBank.rateOfInterest() +"\n HdfcBank : " + hdfcBank.rateOfInterest());
	}

}
