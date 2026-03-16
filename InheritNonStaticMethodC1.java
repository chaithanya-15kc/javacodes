package ab62;

public class InheritNonStaticMethodC1 extends InheritNonStaticMethodP1 {
	
	void method2() {
		System.out.println("Non Static Method-->Child Method");
	}

	public static void main(String[] args) {
		// For Non Static method inheritance - Always create an object of Child class
		InheritNonStaticMethodC1 Childreferencevar = new InheritNonStaticMethodC1();
		Childreferencevar.method1();
		Childreferencevar.method2();
		}

}
