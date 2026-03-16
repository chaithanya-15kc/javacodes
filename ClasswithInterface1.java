package ab62;

public class ClasswithInterface1 implements Interface1{

	public static void main(String[] args) {
		ClasswithInterface1 I1 = new ClasswithInterface1();
		I1.method1();
		I1.method2();
	}

	@Override
	public void method1() {
		System.out.println("This logic with us --> M1");
		
	}

	@Override
	public void method2() {
		System.out.println("This logic with us --> M2");
		
	}

}
