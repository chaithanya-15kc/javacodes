package ab62;

public class BothStaticNonStaticMethod {
	//Both Static and Non Static Method
	void M1() {
		System.out.println("Non Static Method");
	}

	static void M2() {
		System.out.println("Static Method");
	}
	
	static void M3() {
		System.out.println("Static Method");
	}
	
	public static void main(String[] args) {	
		//non static method access
		BothStaticNonStaticMethod m1= new BothStaticNonStaticMethod();
		m1.M1();
		
		//static method access
		M2();
		M3();

	}

}
