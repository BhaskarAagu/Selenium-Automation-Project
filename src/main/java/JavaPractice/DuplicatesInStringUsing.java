package main.java.JavaPractice;

public class DuplicatesInStringUsing {

	public static void main(String[] args) {

				       String s = "reverse each word in a string";
				       int count;
				       
				   char str[] =    s.toCharArray();
				
				   System.out.println(str.length);
				   for (int i=0; i<str.length; i++) {
					   count = 1;
					      for (int j=i+1; j<str.length; j++)
					   {
						  if ( str[i]==str[j] && str[i] !=' ') 
						  {
							  count++;
							  str[j]='0';
//							  System.out.println(str);
							  
						  }
					   }
					   if (count>1 && str[i]!='0') {
						   System.out.print(str[i] + " ");
					   }
				   }
		  
		
	}

}
