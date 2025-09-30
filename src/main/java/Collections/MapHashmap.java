package main.java.Collections;

import java.util.HashMap;
import java.util.Set;


public class MapHashmap {

//***	Map is another interface, HashMap and Hashtable classes implements Map. Map stores values in key, value pattern
// ***  in Map we use put method  to insert key values,
//	 We have 4 classes to implement Map Interface - HashMap, HashTable, TreeHashMap, LinkedHashMap
//	HashTable is same as HashMap, but HashMap is enhanced version of HashTable. HashMap allows 1 null key, but HashTable won't allow.

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        HashMap<String,String>  hm=new HashMap<String,String>();

        hm.put("MyName", "Bhaskar");
        hm.put("City", "Hyd");
        hm.put("Company", "Infor");
        System.out.println(hm);        // to print all the values in Map
        System.out.println(hm.get("MyName"));    //get is used to print specific value of a given key
        System.out.println(hm.values());

        Set<String> keys = hm.keySet();           // Storing the Keys values in Set and printing all the  key and value using for loop

        for(String key : keys)
        {
            System.out.println(key +"  " + hm.get(key) );
        }
    }

}

