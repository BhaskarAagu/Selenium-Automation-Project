package main.java.JavaPractice;

public class ConstructorWithThisKeyword {
	
	String name;
	int age;
	 
	public ConstructorWithThisKeyword(String name, int age)
	{
		this.name=name;                // To avoid the confusion between class variables and paramerers we use this keyword.
		this.age=age;						// Super Keyword is used to call parent class constructor
		System.out.println(name	);
		System.out.println(age);
	}
	
	
		
  public static void main(String[] args) {
	  ConstructorWithThisKeyword obj = new ConstructorWithThisKeyword("Bhaskar", 27 );	
	  
	  
	}

}
