package main.java.JavaPractice;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesinIntegerArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
					
		int [] duplicates = {1,2,2,3,2,4,4,3,5,6};
		
		
		Set <Integer> output = new LinkedHashSet<Integer>();
		
		for ( int i=0;i<duplicates.length;i++)
		{
//			System.out.println(duplicates[i]);
			
			output.add(duplicates[i]);
			
		}
		System.out.println(output);
									
		}
		
	
	}


