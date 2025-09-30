package main.java.JavaPractice;

public class SumOfdigitsInaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str ="125632";
		int sum=0;
		
		for ( int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			if (Character.isDigit(ch))
			{
				sum= sum + Integer.parseInt(""+ch);
			}
			
		}
		System.out.println(sum);

	}

}
