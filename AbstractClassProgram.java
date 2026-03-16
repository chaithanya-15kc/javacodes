package ab62;

abstract class AbstractClassProgram2 {//50% abstraction
	abstract void Method5();
	abstract void Method4();
	void Method6() {   //concrete method
		System.out.println("Real Logic for method6");
	}
}

abstract class AbstractClassProgram1 extends AbstractClassProgram2{//100% abstraction
	abstract void Method3();
	abstract void Method2();
}

public class AbstractClassProgram extends  AbstractClassProgram1{
	void Method1() {
		System.out.println("Real Logic for method1");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbstractClassProgram ab= new AbstractClassProgram();
		ab.Method1();
		ab.Method2();
		ab.Method3();
		ab.Method4();
		ab.Method5();
		ab.Method6();
	}

	@Override
	void Method3() {
		System.out.println("Real Logic for method3");
		
	}

	@Override
	void Method2() {
		System.out.println("Real Logic for method2");
	}

	@Override
	void Method5() {
		System.out.println("Real Logic for method5");
	}

	@Override
	void Method4() {
		System.out.println("Real Logic for method4");
	}

}
