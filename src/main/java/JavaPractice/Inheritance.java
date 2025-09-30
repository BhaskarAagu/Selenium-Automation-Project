
public class Inheritance extends ParentClass{

//	To implement code reusbility in project we use inheritance
//	Inheritance is a mechanism in which one class acquires all the properties and behaviors of another class with the specific relationship. 
//	Using parent class properties in child class is called Inheritance
//	 we use extends keyword to implement inheritance
//	 multiple inheritance is not allowed in java
	
//	We have two types of inheritances Multiple Inheritance and Multilevel Inheritance
/***	Multiple Inheritance is like  "subclass extends super1,supere2" - this kind of inheritance not support at class level,
		it is possible with interfaces      */
	
	/* Multi level inheritance is like    we have method m1 in class a and m2 in class b . 
	 * here we are extending class a in class b like - b extends a    - so here we can access m1 in b also
	 * Now we also have class c , if we want to use m1 & m2 in class then we can extends b like "c extends b" - so here we have access for m1 and m2 
	 *  
	 */
	
	
//	in below example i have created methods in ParentClass and using them here with extends keyword
	
	
	public static void main(String[] args) {
		
		Inheritance inh = new Inheritance();
		inh.Jawa();
		inh.Colour();
		
	}
	


}
