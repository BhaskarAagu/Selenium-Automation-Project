
public class Multidimentionalarray {

	public static void main(String[] args) {

//The Java multidimensional arrays are arranged as an array of arrays i.e. each element of a multi-dimensional array is another array  it is used to represent a table of values with rows and columns 

		int [][] a = new int[2][3]; // Declaring : here we are allocation memory for two dimensional array  it means 2 rows and 3 columns
		
		a[0][0]=1;  			// Initializing values
		a[0][1]=4;
		a[0][2]=6;
		a[1][0]=7;
		a[1][1]=3;
		a[1][2]=9;
		
//		System.out.println(a[1][2]); // to print specific index value we can print like this 
		
//		To initializing in one line below is the example
		
		int [][] b = {{2,3,4},{7,6,8}};    // Here we used two braces for 2 rows and added values to
		
	for (int i=0;i<2;i++)
	{
		for (int j=0;j<3;j++)
		{
		System.out.println(a[i][j]);
		}
	}
		
	}

}
