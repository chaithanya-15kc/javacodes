package ab62;

public class MethodOverloading {
	//Method Overloading Concept --> static method
	static void mo1() 
	{
		String c="chai";
		System.out.println(c);		
	}
	
	static void mo1(int a)
	{
		int c=8+a;
		System.out.println(c);
	}
	
	static void mo1(int a, String b)
	{
		String c=a+b+6;
		System.out.println(c);
	}
	static void mo1(int a, double b)
	{
		double c = 6+a+b;
		System.out.println(c);
	}

	public static void main(String[] args) {
		mo1();
		mo1(20);
		mo1(20," Rushank ");
		mo1(50, 2.44);	

	}

}
