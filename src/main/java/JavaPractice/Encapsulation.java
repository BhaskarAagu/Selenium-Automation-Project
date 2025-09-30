//	Video link: https://www.youtube.com/watch?v=YbqneqDIZh8      - by Telusko Navin Reddy
/*	Encapsulation in Java refers to integrating data (variables) and code (methods) into a single unit. In encapsulation, 
 * a class's variables are hidden from other classes and can only be accessed by the methods of the class in which they are found.
 * 
 * Simply Encapsulation = Hiding data + Abstraction
*/	

class Human {          			
	
  private int age;            	// Now declared a private variables age, name and initialized value, if these variable directly try to access in Encapsulation class it won't work because it is private
  private String name;			
  
  public int getAge()
  {
	  return age;
  }
  public void setAge(int a)       // Here we are initializing the age value as a and  a can be provided in the Encapsulation class
  {
	  age=a;
  }
  
    public String getName()
  {
	  return name;
  }
    
   public void setName(String n)      // same here also initializing name as n and n value can be provided in the Encapsulation class
   {
	   name = n;            
   }
	
}

public class Encapsulation {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		   Human human = new Human();    // Here created an object for th above class 
//		   System.out.println(human.age);  // and try to access the variables, but it won't allow as age is private
		   
		   human.setAge(30);               // We are assigning values with the help of set methods and getting values with the help of get methods.
		   human.setName("Bhaskar");
		   
		   System.out.println(human.getName()+ ":" + human.getAge());     // Here we are calling the methods not private variables. then those are accessed
	
	}
	
}
