
public class DuplicateWordsinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String str = "selenium with java selenium with python";
		
		String [] words = str.split(" ");
		int count;
		
		for ( int i=0;i<words.length;i++)
		{
//				System.out.println(words[i]);
				count=1;
				for (int j=i+1;j<words.length;j++)
				{
					if(words[i].equals(words[j]))
					{
						count++;
//						System.out.println(count);
					}
				}
				if(count>1)
				{
				System.out.println(words[i]+" " + count);
				}
		
		}

	}

}
