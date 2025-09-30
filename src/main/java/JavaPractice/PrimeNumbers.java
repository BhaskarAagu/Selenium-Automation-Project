package main.java.JavaPractice;

public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Print Prime numbers between 1 and 100 ================== Program 3
//		A Prime number is divisible by itself and 1 , 0 & 1 are not prime numbers.

		for (int i = 1; i < 100; i++)     // we are iterating through each number
		{
			boolean isPrime = true;    // initialized isPrime as true
			if (i > 1)                  // we are checking condition if number is lessthan or eq to 1 it goes to else else condition and makes isPrime false
			{
				for (int j = 2; j < i; j++) {
					if (i % j == 0)         // here it is divided by j and if reminder is 0 then it is not a prime number and it makes isPrime as false
					{
						isPrime = false;
					}
				}
			} else {
				isPrime = false;
			}

			if (isPrime) {
				System.out.print(i + " ");     // Now Printing i if it is only isPrime is true.
			}


		}

//		System.out.println(isPrimeNumber(4));
	}

//	To check whether entered number is prime number or not =============== prime program 4

//Creating method outside the main method

//public static boolean isPrimeNumber (int num) {
//
//if (num<=1) {
//	return false;
//}
//for (int i=2;i<num;i++){
//		if (num%i==0)

//	
//		return false;
//		}
//}
//		return true;
//
//}
//
}