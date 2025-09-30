	
public class ReverseString {

	public static void main(String[] args) {

//		We can reverse a string in two ways 
//	***	Method 1 - Using length and charAt mehtods.
		
		String s="Reverse";    // initializing a string.
		
		int len=s.length(); // Method length gives the length of the string
		
//		for (int i=len-1;i>=0;i--)
//		{
//			System.out.println(s.charAt(i));   // If we print reverse like this we will get result in each char in each line. so below used
//		}
	
	
	   String rev="";
	   for (int i=len-1;i>=0;i--) {
		   rev=rev+s.charAt(i) ;     // adding each reveresed character with rev string
	   }
		
	   System.out.println(rev);
	   
	   
//	   Method2; Using StringBuffer class
	   
	   StringBuffer sb=new StringBuffer(s);
	   System.out.println(sb.reverse());       // Reverse function is available in only StringBuffer class not available in String.
		
	   
	   
	}

}
