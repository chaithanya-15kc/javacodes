package ab62;

public class MethodNonStaticOverloading {
	//Method Overloading Concept --> non static method
	void mo1() 
	{
		String c="chai";
		System.out.println(c);		
	}
	
	void mo1(int a)
	{
		int c=8+a;
		System.out.println(c);
	}
	
	void mo1(int a, String b)
	{
		String c=a+b+6;
		System.out.println(c);
	}

	public static void main(String[] args) {
		MethodNonStaticOverloading MO = new MethodNonStaticOverloading();
		MO.mo1();
		MO.mo1(100);
		MO.mo1(20, "Chai");
//		mo1();
//		mo1(20);
//		mo1(20," Rushank ");

	}

}
