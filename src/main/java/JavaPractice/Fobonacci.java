
public class Fobonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		0,1,1,2,3,5,8,13.......
		
int a=0,b=1,c,i,count=10;

System.out.print(a);
System.out.print(b);

for (i=2;i<count;i++)
{
	c=a+b;
	System.out.print(" "+c);
	a=b;
	b=c;
}
		
		
	}

}
