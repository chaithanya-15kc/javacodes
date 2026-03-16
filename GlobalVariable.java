package ab62;

public class GlobalVariable {
	static int a=60;//Global Variable - global value 10
	double d=20.3;//Global Variable-->instance variable(which are non static)
	static int c=40;
	static int x;//default global variable for int
	static short y;//default global variable for short
	static long z;//default global variable for long
	static boolean b;//default global variable for boolean
	static String s;//default global variable for String
	static double d1;//default global variable for double
	
	final static int r=10;//Final Variable
	static void s1() {
		System.out.println("Global Variable --->"+GlobalVariable.a);//Global Variable o/p
		System.out.println("Global Variable --->"+c);
	}
	public static void main(String[] args) {
		//r=100;//not possible
		System.out.println("Final Variable --->"+r);
		System.out.println("Global Variable --->"+c);
		System.out.println("Global Variable --->"+c+a);
		s1();
		
		System.out.println("default Value of int --->"+x);//for int default value is 0
		System.out.println(y);//for short default value is 0
		System.out.println(z);//for long default value is 0
		System.out.println(b);//for Boolean default value is false
		System.out.println(s);//for string default value is null
		
		GlobalVariable g1 = new GlobalVariable();
		g1.d= 600;//updated non static variable value
		System.out.println(g1.d);//non static global variable access  - its a Instance variable
		
		//Updating static variable
		a=100;//local value 100 --its updating a value
		System.out.println(a);
	}
}
