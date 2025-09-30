package main.java.JavaPractice;

public class stringlengthwithoutlengthmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		To get the length of a string using inbuilt method we can use below method.
			
			String str = "revere";
			
			int count=0;
			
			char [] ch = str.toCharArray();	
			
			for ( char len:ch)
			{
				count++;
			}
			System.out.println(count);



	}

}
