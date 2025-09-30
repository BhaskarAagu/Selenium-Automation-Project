package main.java.JavaPractice;


public class CallByVal {
    // Call by value : Argument value is copied and passed to parameter is called Call by value ( Sending argument copies to parameter is nothing but call by value)
//	Once arguments passed to parameters, if variable copy changes inside the function will not effect outside variable value
    int a;
    int b;						// Here Defining two global variables ( non static)

    public static void  add (int x, int y) {
        x=10;
        System.out.println("Method Result "+ (x+y) );

    }



    public static void main(String[] args) {

        CallByVal obj = new CallByVal();

        obj.a=5;
        obj.b=6;
        System.out.println("before passing " + (obj.a+obj.b));
        add (obj.a, obj.b);  // Passing arguments into parameters

        System.out.println("After Passing " + (obj.a+obj.b));
    }
}

