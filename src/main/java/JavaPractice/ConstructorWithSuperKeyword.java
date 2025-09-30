package main.java.JavaPractice;

public class ConstructorWithSuperKeyword extends Constructor{

    //	 Using Constructor class properties using inheritance
    public ConstructorWithSuperKeyword()
    {
        super ();
//		System.out.println(i);
        System.out.println("Child Class constructor");
    }

    public static void main(String[] args) {

        ConstructorWithSuperKeyword obj = new ConstructorWithSuperKeyword();	  // This time First Parent class default constructor called first then current class constructor next
//		ConstructorWithSuperKeyword obj1 = new ConstructorWithSuperKeyword(15);

    }

}

