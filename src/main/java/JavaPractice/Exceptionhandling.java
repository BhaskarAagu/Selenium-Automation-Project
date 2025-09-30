package main.java.JavaPractice;

public class Exceptionhandling {

	public static void main(String[] args) {
		
//	***	Exception handling is used to handle the exceptions to not fail the script.

//		try - catch mechanism
//***  try block can be followed by multiple catch blocks		
//		catch block should be an immediate block after try, there should not be any code between try and catch blocks
		
//		finally - finally block is used to execute the code inside the finally block irrespective of error caught or not in catch block
//	***  it should be used followed by try , it is basically used to close browser or delete cookies after test executes	
		
		
		int a=5,b=0;
		
		
		try 
		{
			int [] c= {3,4,5};
			System.out.println(c[3]);               // here array size is 3 means 2 from 0th index, but trying to print 3rd index. so it will caught in index out of bound catch block.
		
		}
		
		
		
		catch (ArithmeticException ae)
		{
			System.out.println("found index out of bound");
		}
		catch (IndexOutOfBoundsException ob)
		{
			System.out.println("found index out of bound");
		}
		catch (Exception e)		// this Exception catch block should always put at last, we should not use put at begenning, if we do so it won't reach other catch block
		{
			System.out.println("Error found");
		}
		
		
	}

}
