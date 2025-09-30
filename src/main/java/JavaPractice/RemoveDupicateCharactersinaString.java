package main.java.JavaPractice;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDupicateCharactersinaString {

	public static void main(String[] args) {
		
		String str = "bhasskaakdkhgkhdk";
		
		int len = str.length();
		
		Set<Character> set = new LinkedHashSet<Character>();  // Here we declared a linkedhashset, because it won't allow duplicates and maintain sequence
		
		for ( int i=0;i<len;i++)
		{
			set.add(str.charAt(i));
		}
		
		System.out.println(set);
		
		StringBuffer sb = new StringBuffer();
		for ( char c:set)
		{
			sb.append(c);
		}
		
		System.out.println(sb);
		
		

	}

}
