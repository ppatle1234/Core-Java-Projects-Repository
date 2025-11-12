package com.statics.core;

 /*   final class Company {
	
      }

      class Salary extends Company{     // final Class Cant Extends
	
      }     */
   
/* class Company {
	 
	// final Method Cant Override
    final void show(int custId, String custName) {
		System.out.println("\n Cust Id : " + custId + "\n Cust Name : " + custName);
	}
}

  class Salary extends Company{     // final Method Cant Override

	@Override
	void show(int custId, String custName) {
		// TODO Auto-generated method stub
		super.show(custId, custName);
	}
 }     */

class Company {
	
 //	final int custCode = 1011;     Declare variable with final We cant reinitialize.. 
	int custCode = 1011;
    void show(int custId, String custName) {
    	custCode = 890;
		System.out.println("\n Cust Id : " + custId + "\n Cust Name : " + custName + "\n CustCode: " + custCode);
	}
}

class Salary extends Company{    

	@Override
	void show(int custId, String custName) {
		// TODO Auto-generated method stub
		super.show(custId, custName);
	}
 }  

public class Final {

	public static void main(String[] args) {
		
		Salary salary = new Salary();
		salary.show(121, "Prashant Patle");
	}
}
