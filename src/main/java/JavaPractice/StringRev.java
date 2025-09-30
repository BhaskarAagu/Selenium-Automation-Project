
public class StringRev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
					String str = "stringstr";
					int len = str.length();
					String rev="";
					for(int i=len-1;i>=0;i--)
					{
						char ch = str.charAt(i);
						rev=rev+ch;
			
						}
					System.out.println(rev);
		
	}
}
