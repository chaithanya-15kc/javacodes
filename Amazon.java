package ab62;
public class Amazon
{
	 Amazon() //non parametrized Constructor
	{
		System.out.println("It is a Constructor 1");
	}
	 Amazon(int a,int b,double c) // parametrized Cons
		{
		
		 double d=a+b+c;
		 System.out.println(d);
		 System.out.println("It is a Constructor 3");
		}
	 Amazon(int a) // parametrized Cons
		{
		 //System.out.println(a);
			System.out.println("It is a a--Constructor 2");
		}
	public static void main(String[] args)
	{
		Amazon a1=new Amazon();
		Amazon a2=new Amazon(100);
		Amazon a3=new Amazon(100,20, 2.55);
		
	/*	new Amazon();
		new Amazon(100,200,3.21);//2nd syntex of creating an Object
		new Amazon(100);
		
	
	*/

		}
	
}
