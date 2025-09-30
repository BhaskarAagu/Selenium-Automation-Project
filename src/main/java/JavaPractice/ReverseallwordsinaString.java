package main.java.JavaPractice;

public class ReverseallwordsinaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
String str = "selenium using java selenium using python";
		
		String [] words = str.split(" ");
		String Reversedstring = "";
		
		for (int i=0;i<words.length;i++)
		{	
			String revesedword =" ";
				
			char []ch = words[i].toCharArray();
			for ( int j=ch.length-1;j>=0;j--)
			{
				revesedword = revesedword+ch[j];
			}
			Reversedstring = Reversedstring+revesedword+" ";
			
		}
		System.out.println(Reversedstring);

	}

}
