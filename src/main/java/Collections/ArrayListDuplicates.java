package main.java.Collections;

import java.util.ArrayList;
import java.util.HashSet;

public class ArrayListDuplicates {

    public static void main(String[] args) {

        ArrayList<String> duplicate=new ArrayList<String>();

        duplicate.add("one");
        duplicate.add("two");
        duplicate.add("three");
        duplicate.add("one");

//		System.out.println(duplicate);

        HashSet<String> s=new HashSet<String>();

        for (String dup : duplicate)
        {
            if (s.add(dup)==false)
            {
                System.out.println(dup);
            }
        }

    }

}

