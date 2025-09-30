package main.java.JavaPractice;
//  Abstraction is a process of hiding the implementation details and showing only functionality to the user
//	** In Interface every method is Abstract that means, each method of interface does not have body.
//	*** in Abstract class we have some methods implemented and few are not, we need to define the body for the non implemented methods.

	//	*** If a class has Implemented methods and non implemented methods then that class is Abstract class
//	Abstraction classes achieves Partial Abstraction , Interfaces on the other hand are used to achieve 100% abstraction to hide the implementations


public class Abstraction extends Aircraftrules {    
	
//***  extends used to get properties from parent class, where as implements used in interface 
//	*** Multiple inheritances not accept in java, we can call only one class using extends , it can be done in interfaces
// *** Inheritance is Using the properties from the parent class to child class using extends keyword
// ***  When ever we are inheriting methods from abstract classes , we must implement the methods in child class which are unimplemented in parent class
// *** We are not allowed to create object for abstract class
	public static void main(String[] args){
		
		Abstraction abs = new Abstraction();
		
		
		abs.bodycolour();
		abs.engine();
		abs.Speed();
		abs.safety();
	}
	
	@Override
	public void bodycolour() {
		System.out.println("Blue and white colour on the body");
				
	}
	
	

	
}
