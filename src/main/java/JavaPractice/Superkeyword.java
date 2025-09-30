
public class Superkeyword extends Guest{

		
// 	Super Keywork is used to refer the super class properties in the child class if same property available in child class also.
	
//  Here in Guest class we have a  read method. and called read method here. 
	
	
	public void Write()
	{
		read();     // Here this read method is referring to this class method, so if user want to refer to Super class method then need to use "super" keyword as below
		super.read();  // here this read method is refers to  Guest (super) class
		
		
		System.out.println("write code");
	}
	
	
	public void read()
	{
		System.out.println("read method in sub class");
	}
	

}
