


import java.util.HashMap;
import java.util.Map;

public class DuplicateCharinStringUsingCollections {

	public static void main(String[] args) {
	
		CountofDuplilcates("Bhaskar  r");
		
	}

	public static void CountofDuplilcates(String str	)
	{
	Map <Character, Integer> output = new HashMap<Character, Integer>();
	for ( int i=0; i<str.length(); i++) {
		
		char ch = str.charAt(i);  //Bhaskar
		
		if (output.containsKey(ch)) {
			output.put(ch, output.get(ch)+1);
		}
		else {
			output.put(ch,1);
		}
	}
	System.out.println(output);
	
	
	}
	
	
	
	
}
