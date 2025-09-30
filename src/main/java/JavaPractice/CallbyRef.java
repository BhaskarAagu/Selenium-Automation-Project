package main.java.JavaPractice;


public class CallbyRef {

    int a;
    int b;    // Declared two Global variables


    public static void add ( CallbyRef obj , CallbyRef obj1 )
    {
        obj.a=45;
        System.out.println("Mehtod value " + (obj.a+obj.b));
    }



    public static void main(String[] args) {
// Call by Reference is , Sending the address( Reference) of variables to parameters,
//	Here once we sending the address of the variables , if variables  changes inside the method also effects the variables which are outside of the function

        CallbyRef obj = new CallbyRef();
        CallbyRef obj1 = new CallbyRef();

        obj.a=3;
        obj.b=5;
        System.out.println("Printing Before Calling Reference " + (obj.a+obj.b));
        add(obj,obj);  // Here We called Reference variables    , Now inside method obj.a  value will effect outside method value

        System.out.println("Printing after calling Reference"+ (obj.a+obj.b));
    }

}
