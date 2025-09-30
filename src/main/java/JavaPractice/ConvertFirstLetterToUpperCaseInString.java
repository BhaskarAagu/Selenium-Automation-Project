package main.java.JavaPractice;

public class ConvertFirstLetterToUpperCaseInString {

	public static void main(String[] args) {

		String str = " i    am bhaskar    yadav";
		System.out.println(str);
		String replacedstring = str.replaceAll("\\s{2,}", " ").trim();
		System.out.println(replacedstring);
		
		String [] words = replacedstring.split(" ");
		
		for (String word:words) // here we are using enhanced for loop
			
		{
			System.out.print(word.substring(0, 1).toUpperCase()+word.substring(1, word.length())+" ");
		}
		
		// Understand the SubString Concept Her, if  "string".substring(0,1) returns s , (1,3) returns tr
		
	}

}
