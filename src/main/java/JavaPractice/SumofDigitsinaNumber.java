package main.java.JavaPractice;

public class SumofDigitsinaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=234565;		
		
		int sum=0;
		int b;	

		while(a>0)
		{
		b=a%10;    // to get the last digit
		a= a/10;   // to remove the last digit
		sum=sum+b;
		}
		System.out.println(sum);
	
	
}

	}


