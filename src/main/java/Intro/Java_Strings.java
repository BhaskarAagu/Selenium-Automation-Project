package main.java.Intro;


public class Java_Strings {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

//  ===========================================Strings==============================================
//***		String is an Object and it represents sequence of characters

//		String can be defined in two ways
//		Method 1 - String Literal
//		Syntax - String objectname = "stringvalue";

        String s = "Selenium";
        String s1 = "Selenium";  //*** IF we declare same string value using String literal it wont create new object. it points to the old object with the same value

//		Method 2 - Using new Operator
//		Syntax - String variable/string name = new String("Value");

        String s2 = new String ("Welcome");
        String s3 = new String ("Welcome");  // *** Using new operator if we declaring same string value, new object will create as we explicitly mentioning new operator.

        String s4 = "Splitting string values";
        String[] Splittedstring = s4.split("string");    // split is the method of string object used to split the words in the string. then it will act as Array of strings
        System.out.println(Splittedstring[0]);
        System.out.println(Splittedstring[1]);
        //	System.out.println(Splittedstring[2]);
        System.out.println(Splittedstring[1].trim());  	// since delimiter value is  "string" in above String we have spaces before and after for other vlaues, we can remove with trim.

        for (int i=0; i<s4.length(); i++)
        {
            System.out.println(s4.charAt(i));			// *** Here we are priting the each character one by one, considering it is a array of characters, so "CharAt" is the method to consider string as array of characters

        }
// *** Print the string in reverse order
        for (int i=s4.length()-1; i>=0; i--)
        {
            System.out.println(s4.charAt(i));	// here we changed the logic in for loop, it starts printing from length-1 to 0  by decreasing
        }


    }

}

