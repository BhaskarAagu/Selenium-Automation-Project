
public class ConvertUpperCaseLowerCase {

	public static void main(String[] args) {

		StringBuffer str = new StringBuffer("BhasKar Yadav");
		convert(str);
		
	}

	public static void convert (StringBuffer str)
	{
		for ( int i=0;i<str.length();i++)
		{
			char ch= str.charAt(i);
			if(Character.isLowerCase(ch))
			{
				str.setCharAt(i, Character.toUpperCase(ch));
			}
			else
			{
				str.setCharAt(i, Character.toLowerCase(ch));
			}
		}
		System.out.println(str);
	}
	
	
	
}
