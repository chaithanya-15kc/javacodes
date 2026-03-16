package ab62;

public class GlobalVariable2 {

	public static int a=10; //Global variable
	
	public static void main(String[] args) {
		int a1=100;//local variable
		a=200;//Global variable updated value
		System.out.println(a1);//local variable
		System.out.println(a);//global variable
		System.out.println(GlobalVariable2.a);//accessing global variable from different class the method using (classname.variablename)

	}

}
