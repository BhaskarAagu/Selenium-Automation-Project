package main.java.JavaPractice;

public class Factorial {

    public static void main(String[] args) {
//		Factorial of 6 is 6*5*4*3*2*1 = 360

        int number=5,fact=1;


        for (int i=1;i<=number;i++)
        {
            fact=fact*i;
        }

        System.out.println("Factorial of " + number + "is " + fact);
    }

}

