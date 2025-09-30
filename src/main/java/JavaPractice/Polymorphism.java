package main.java.JavaPractice;

public class Polymorphism extends Aircraftrules {
	
//		
//	We have two types of Polymorphisms, Compile time polymorphism & run time polymorphism
//	 To achive compile time polymorphism we use method overloading
//	 To achive run time polymorphism we use  method overriding.
	
	
//   Method Over Loading : if we have same method name morethan once but with different parameters then it is called method overloading
//	 			the rule should be type parameters or number of parameters or order of parameters should be different.
	
//	ex: here we have number parameters different.
	
	
	public void add (int a, int b)
	{
		// addition code
	}
	
	public void add (int a, int b, int c)   // here we have two methods with same name but with different parameters. 
	{
		// code for 3 parameters
	}
	
//	ex :2  we can have two same methods with different types
	
	public void mult (int a, int b)
	{
		
	}
	
	public void mult (double a, double b)
	{ 
		
	}
	
//	ex:3 we can have two same methods names with different parameter order
	
	public void sub (String a, int b)
	{
		
	}
	
	public void sub (int a, String b)
	{
		
	}
	
//	Method Overriding: Method Overriding is modifying the parent method implementation in child class. here method name and parameters remains same as per parent class
	
//	Ex:  we have a Aircraftrules class and engine method. so i extended Aircraftrules class in this class. and changed the engine implementation
	
//	    public void engine()				
//	    
//	    {
//	    	System.out.println("overrided the engine method");
//	    }
	
	    public static void main (String[]args) {
	    	
	    	Polymorphism ply = new Polymorphism();
	    	ply.engine();								// when you over the mouse on engine it refers to this class
	    }												// if you comment the above method and over the mouse on engine it refers to parent class


	@Override
	public void bodycolour() {

	}
}
