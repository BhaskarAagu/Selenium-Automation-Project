package main.java.Collections;

import java.util.ArrayList;

// *** The Collection in Java is a framework that provides an architecture to store and manipulate the group of objects.

public class ArrayListExample {

//	*** Array list is a class in Java,  in Arraylist we can add values dynamically ( dynamic size ) . we can add & delete values in Arraylist
//	Syntax:  ArrayList<datatype> objname = new ArrayList<datatype>()

//	*** all the classes Arraylist, linkedlist, vector accepts the duplicates in the string where as array won't allows

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        ArrayList<String> a = new ArrayList<String>();

        a.add("One");
        a.add("Fourth");							// add methods adds the strings into array
        System.out.println(a);
        a.add(1, "Second");							//
        System.out.println(a);
        a.add("Five");
        //a.remove(3);                             	// remove removes the string from the given index place
        System.out.println (a.get(1));             	//get(indexnumber) prints the string of the given indexnumber
        System.out.println(a);
        System.out.println(a.contains("Fi"));
        System.out.println(a.contains("Five"));  	// contains will return the true or false if given string is available in arraylist or not
        System.out.println(a.indexOf("Second"));    // indexof method provides the index number of the provided string
        System.out.println(a.size());				// size() method provides the size of the arraylist
        System.out.println(a.isEmpty());			// isEmpty tells whether array is empty or not
    }

}
