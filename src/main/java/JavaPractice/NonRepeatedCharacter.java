	import java.util.HashMap;
import java.util.Map;

public class NonRepeatedCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "stringstr";
		int len = str.length();
		
		Map<Character,Integer> map = new HashMap<Character,Integer>();
		for (int i=0;i<len;i++)
		{
			char ch= str.charAt(i);
					if (map.containsKey(ch))
					{
						map.put(ch, map.get(ch)+1);
					
					}
					else
					{
						map.put(ch, 1);
					}
		}
		for (int i=0;i<len;i++)
		{
			char ch=str.charAt(i);
			if (map.get(ch)==1)
			{
				System.out.println(ch);
			
			}
		}
	}

}
