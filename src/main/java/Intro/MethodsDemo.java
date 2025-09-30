package main.java.Intro;


public class MethodsDemo {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        MethodsDemo object = new MethodsDemo(); // To access any methods inside a class, we should create a Object.
        //object.getData();        				// Calling Method syntax - object.mehtod();

//		String name = object.getData();			// Storing the return type value in a variable and printing that value.
//		System.out.println(name);

//		getData2();
        String name2= getData2();
        System.out.println(name2);
    }
//  *** ========================Methods=============================================
//		A Java method is a collection of statements that are grouped together to perform an operation / Reusable code written inside a block
//		Method can not be created inside the main block, Java wont allow to declare methods inside the main block

//		public String getData()     //*** Public is a access modifier. when u use public to create any method, this method can be used in another class also
//									//*** void - is used when that method returns nothing. if it returns anything we should provide the related data type
//		{							//*** Static - static keyword is a non access modifier used for methods and attributes, Static method can be accessed without creating object of class
//			System.out.println("Methods introduction");
//			return "Bhaskar Yadav";
//		}

    public static String getData2()
    {
        System.out.println("static method");
        return "Static methods can be accessed without object of class";

    }









}
