package main.java.JavaPractice;

/**
 *
 */

/**
 * @author Bhaskar
 * This class describes what is ternary operators :
 * Ternary operators also called as conditional operator in java, we can use this instead of if else condition.
 *
 * Syntax:     Exp1 ? Exp2 : Exp3;
 */
public class TernaryOperator {


    public static void main(String[] args) {

        int num = 6;
        String result;

        result = (num%2==0) ? "Even" : "Odd" ;
        System.out.println(num +" is " + result);

    }

}

