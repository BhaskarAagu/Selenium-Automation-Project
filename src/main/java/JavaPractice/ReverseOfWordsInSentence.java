
public class ReverseOfWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Reverse of String";
		
				
		String[] strary = str.split(" ");
		
		System.out.println(strary.length);
		
		for (int i=strary.length-1;i>=0;i--)
			
		{
			System.out.print(strary[i]+" ");
		}
		

	}

}
