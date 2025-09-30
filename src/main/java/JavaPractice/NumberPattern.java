package main.java.JavaPractice;


public class NumberPattern {

    public static void main(String[] args) {

		/*  To print below pattern
		1
		2 2
		3 3 3
		4 4 4 4
		*/
//		for (int i =1; i<=4; i++) {
//			for (int j=1; j<=i; j++)
//			{
//				System.out.print(i+" ");
//
//			}
//			System.out.println( );
//
//		}
			/*  To print below pattern
			1
			1 2
			1 2 3
			1 2 3 4
			*/
//			for ( int i =1 ;i<=4; i++) {
//				for (int j=1; j<=i; j++)
//				{
//					System.out.print(j+" ");
//
//				}
//				System.out.println( );
//		}

			/*  To print below pattern
			1
			2 3
			4 5 6
			7 8 9 10
			*/

//			int count =1;
//			for ( int i =1; i<=4; i++) {
//				for (int j=1; j<=i; j++)
//				{
//					System.out.print(count+" ");
//							count++;
//				}
//				System.out.println( );
//		}

			/*  To print below pattern
			   1
			  2 2
			 3 3 3
			4 4 4 4
			*/

        for ( int i =1; i<=4; i++) {
            for (int j=4; j>=i; j--)
            {
                System.out.print(" ");
            }
            for (int k=1;k<=i;k++)
            {
                System.out.print(i+" ");
            }
            System.out.println( );
        }

			/*  To print below pattern
			   1
			  1 2
			 1 2 3
			1 2 3 4
			*/

        for ( int i =1; i<=4; i++) {
            for (int j=4; j>=i; j--)
            {
                System.out.print(" ");
            }
            for (int k=1;k<=i;k++)
            {
                System.out.print(k+" ");
            }
            System.out.println( );
        }

			/*  To print below pattern
			   1
			  2 3
			 4 5 6
			7 8 9 10
			*/
        int count=1;
        for ( int i =1; i<=4; i++) {
            for (int j=4; j>=i; j--)
            {
                System.out.print(" ");
            }
            for (int k=1;k<=i;k++)
            {
                System.out.print(count +" ");
                count++;
            }
            System.out.println( );
        }


    }

}

