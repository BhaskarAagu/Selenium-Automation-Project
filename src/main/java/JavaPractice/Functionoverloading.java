
public class Functionoverloading {

//*** We have two types of Polymorphism, 1 is Compile time Polymorphism 2. Run time Polymorphism
//	to achive Compile time polymorphism we use method overloading
//	to achive Run time polymorphism we use Method overriding	
	
//	If we have multiple methods with same name but with different arguments is called functionoverlading
// rules to overload - either argument count should be different or argument datatype should be different
	
	
	public int add(int a,int b)
	{
		return a+b;
	}
	
	public int add(int a,int b,int c)
	{
		return a+b+c;
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Functionoverloading FO= new Functionoverloading();

		 System.out.println(FO.add(1, 2));
		 System.out.println(FO.add(2, 4, 6));
	}

}
