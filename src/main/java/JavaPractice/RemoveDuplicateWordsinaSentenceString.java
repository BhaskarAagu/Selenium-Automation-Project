package main.java.JavaPractice;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateWordsinaSentenceString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Name My  is Aagu Bhaskar Aagu Name";
		String output = "";
				
		Set <String> set = new LinkedHashSet<String>();
		String [] words = str.split("\\s+");
		
		for (String word: words)
		{
			set.add(word);
		}
				
			
		output=String.join(" " , set);
		
		System.out.println(output);
			
		
		
		
		

	}

}
