package ab62;

public class Constractor1 {	
	Constractor1()
	{
		System.out.println("Non parameterized Constructor1");	
	}
	
	Constractor1(int a)
	{
		System.out.println("Prameterized Constructor1");	
	}
	
	Constractor1(int a, int b)//Constructor Overloading
	{
		int out = a+b;
		System.out.println(out);
		System.out.println("Prameterized Constructor overloading");	
	}
	public static void main(String[] args) {
		//1st Syntax of creating an Object
		//Constractor1 a1 = new Constractor1();
		//Constractor1 a2 = new Constractor1(266);
		//Constractor1 a3 = new Constractor1(266, 30);
		
		//2nd syntex of creating an Object
		new Constractor1();
		new Constractor1(100);
		new Constractor1(250,30);
	
		
	}

}
