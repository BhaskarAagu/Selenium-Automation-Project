package main.java.Intro;

import java.util.ArrayList;

public class javabasics2 {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

//		If and Else Conditions
//		Find the multiples of 2 in an array ===========================================================

        int[] array = {1,2,3,4,5,6,7,8,34,55,57,56};

        for (int i=0; i<array.length;i++)
        {
            if (array[i]% 2 ==0)
            {
                System.out.println(array[i]);
            }
            else
            {
                System.out.println(array[i] + "is not multiple of 2");
            }
        }

//     Find any one value which is multiple by 2 and stop - break

//		for (int i=0; i<array.length;i++)
//		{
//			if (array[i]% 2 ==0)
//			{
//			System.out.println(array[i]);
//			break;
//			}
//			else
//			{
//			System.out.println(array[i] + "is not multiple of 2");
//			}

//		 ============================Array List =====================================================================
//		Array list is to allocate dynamic size in array, using array we can only allocate static memory. we can't increase array size if required.

//		** ArrayList is one of the class in java. IF you want to access any methods present in the class, you have to create object of that class

        //create object of the class - then call the method like "object.method"

//		*** Java classes are present in Packages. if you want to use any class you have to import the package where the class present in.

//		*** Object Syntax - Classname objectname = new Classname();
//		*** New Operator will allocate memory, so that we use it in Array initialization and in creating objects

//		ArrayList a = new ArrayList();   ---- Syntax of arraylist

        ArrayList<String> a = new ArrayList<String>();  // It states that this Arraylist only stores String values, we are not assigning size, Dynamically we can increase/decrease
        a.add("one");
        a.add("two");									//*** object.method - to use methods in the class of the object. add is the method to add the values
        a.add("three");
        a.add("Four");

        System.out.println (a.get(2)); 					// get is the method to extract values and used in print .


//		}

    }

}

