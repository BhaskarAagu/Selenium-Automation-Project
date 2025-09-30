package main.java.JavaPractice;

public class Overriding extends Aircraftrules {

    // Method Overriding is Replacing the method in child class which already exists in parent class

    public void engine()
    {
        System.out.println("Follow Child Engine guidelines"); // Here we are changed the code inside the body, the same method is available in Parent Class
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        Overriding OR=new Overriding();
        OR.engine();
        OR.bodycolour();
    }

    @Override
    public void bodycolour() {

        System.out.println("Implementing method");
    }

}
