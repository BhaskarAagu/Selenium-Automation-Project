

public class Palindrome {

	public static void main(String[] args) {
	
//		Palindrome is the number should be same if it reversed - 545 - 545
		
		int n=545,rev=0,rem=0;
		int t=n;
		while (n>0) {
			
			rem=n%10;
			n=n/10;
			rev=rev*10+rem;
			
			}
		if (t==rev)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("not palindrome");
		}

	}

}
