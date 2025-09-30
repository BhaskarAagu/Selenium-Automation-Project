package main.java.Intro;


public class Javabasics {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        //Data types in java int,String,char,float/double,boolean
        //decalring variables
        int a; a=3;
        char letter; letter='b';
        String Bhaskar; Bhaskar = "Name";
        double dec; dec = 3.44;
        boolean Car; Car = false;

        System.out.println(a + "Printing" + letter);
        System.out.println("Printing string" + Bhaskar);

        // Arrays in java - we can declare arrays in 2 methods Array index start from 0

        //Method 1 syntax: Datatype[] Arrayname = new Datatype[value]

//		int[] array1 = new int[4];
//		array1[0]= 1;
//		array1[1]= 2;
//		array1[2]= 3;
//		array1[3]= 4;


        // Method 2 syntax: Datatype[] Arrayname = {value1,value2,3,4};

        int[]array2 = {1,2,3,4,5,6,9,12,13};

//		System.out.println(array1[3]);
//		System.out.println(array2[1]);

        //For loop - to iterate the values in Array

//		for (int i=0; i<array1.length; i++)
//		{
//		 System.out.println	(array1[i]);
//
//		}
        for (int i=0; i<array2.length; i++)
        {
            System.out.println(array2[i]);
        }

//		Array of Strings
        String[] name1 = new String[4];
        name1[0]="one1";
        name1[1]="two2";
        name1[2]="three3";
        name1[3]="four4";

        for (int i=0; i<name1.length; i++)
        {
            System.out.println(name1[i]);
        }


//		Enhanced forloop to simplify syntax to above string for loop

        String[] name = {"one","two","three"};

        for (String s: name)
        {
            System.out.println(s);
        }
    }

}
