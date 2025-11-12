package com.fullstack.oopsconcept;

class Company {
	int custCode = 11;
	void companyInfo(int companyId, String companyName, long companyContactNumber) {
		System.out.println("\n Company Id : "+ companyId +"\n Company Name : "+ companyName +
				"\n Company Contact Number : "+ companyContactNumber);
		
	}
	
	void show() {
		System.out.println("Company");
	}
}

class Customer extends Company {
//	int custCode = 111;
	void customerInfo(int customerId, String customerName, long custContNumber) {
		System.out.println("\n Cust Id : "+ customerId +"\n Cust Name : " + customerName +
				 "\n Cust Number : "+ custContNumber);
		
	}	
}

class Service extends Customer {
	
//	int custCode = 1111;
	void serviceInfo(int serviceId, String serviceName) {
		
		System.out.println("\n Service Id : "+ serviceId +"\n Service Name : "+ serviceName + "\n " + super.custCode);

	}
	
	
}
public class MultilevelInheritance {

	public static void main(String[] args) {
		
		Service service = new Service();
		service.companyInfo(101, "TCS", 8438840);
		service.customerInfo(201, "Prashant", 5334550);
		service.serviceInfo(301, "IT");
		
	//	service.show();
	}
}
