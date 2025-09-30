

public class PrintMinimumValue {

	

	public static void main(String[] args) {
		
//		Printing minimum value from a multidimensional array
		
/*         4 5 3
 * 		   7 6 4
 *         8 3 1		
 */
		
		
		
		int [][] abc = {{4,5,3},{7,6,4},{8,3,1}}; // table of 3 rows and 3 columns
		
		int min=abc[0][0];  // assuming minimum value as 1st values means, 0th row 0th column.
		
		for (int i=0;i<3;i++)
		{
			for (int j=0; j<3;j++)
			{				
				if (abc[i][j]< min)
				{
					min = abc [i][j];   // in every iteration it compare the value with minimum value and if its true it stores in min.
								
				}
			}
		}
		System.out.println(min);
		


		
		
		
		
		

	}

}
