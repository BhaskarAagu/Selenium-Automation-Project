
public class ExceptionHandling02 {

	public static void main(String[] args) {

		
//		Exception handling is used to not fail the script if any exception throws
//		Below is the example
		
		
		System.out.println("Handling Exception");
		
		try
		{
		int c=10/0;
		
		System.out.println("Div result " + c);
		}
		catch(ArithmeticException e)
		{
		System.out.println("something went wront" + e.getMessage());	
		}
		
		System.out.println("End");
		
		
		
		
		
		
		
		
		
	}

}
