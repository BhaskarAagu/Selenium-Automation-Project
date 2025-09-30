package main.java.Collections;

import java.util.HashSet;
import java.util.Iterator;

public class HassetExample {



    public static void main(String[] args) {

//	*** Hashset, TreeSet, LinkedHashSet classes implements Set Interface . HashSet also same as ArrayList, below are the differences
//		Set Interface does not allows duplicate values
//		there is no guarantee elements stored in sequential order.

        HashSet<String> hs = new HashSet<String>();

        hs.add("India");
        hs.add("Canada");
        hs.add("Uk");
        System.out.println(hs);
        hs.add("India");                  // Adding inida second time but only one value stored , duplicate rejected
        hs.remove("Uk");
        hs.add("He");
        System.out.println(hs);
        System.out.println(hs.isEmpty());
        System.out.println(hs.size());

        Iterator<String> i = hs.iterator();         // Iterator method is used to read/print the values in each index

        while (i.hasNext())							// hasNext checks whether index is available or not
        {
            System.out.println(i.next()); 			//
        }


    }

}

