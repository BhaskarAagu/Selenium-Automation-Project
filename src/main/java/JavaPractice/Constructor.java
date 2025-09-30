package main.java.JavaPractice;


public class Constructor {

//	 *****  Constructor is a block code similar to method, which is invoked at the time of object creation  ( constructor decides how much space does object required)
//  ***    Constructor is used to allocate the memory to object.
//	****** Constructor is a special method in Java, Constructor name should be same as Class name
//	 ****** Constructor will not return anything.
//	 **     by Default Every class has a constructor ,  so we Have Default constructors also called as Implicit constructor.
//  We can have two constructors in a same class but with different parameters - It is called as constructor overloading

//	 we have 3 types of constructors , 1 is default/implicit , 2 parameterized , 3 non parameterized
// We can only create public, private, protected constructor. We can’t create Static constructors

    //	 Syntax:   accessmodifier Classname () {
//																				}

    int x;
    int y;              // these two are Instance variables

    public Constructor ()                                          // Non parameterized constructor
    {
        System.out.println("Default Constructor");
    }

    public Constructor (int x)    							// Parameterized constructor
    {
        System.out.println(x);

    }


    public static void main(String[] args) {

        Constructor obj  = new Constructor();          // Calling Default contructor
        Constructor obj1 = new Constructor(6);         // Calling single parameter constructor


    }

}
