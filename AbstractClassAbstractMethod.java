package ab62;

abstract class Chaithanya {//Abstract Class ---> It can also have Concrete Methods- Static and Non static method(having implementation in it)
	
	abstract void Method1();//Abstract Method
	abstract void Method2();//Abstract Method
}

public class AbstractClassAbstractMethod extends Chaithanya{
	static void m1() {
		System.out.println("The Logic of Method 1 is here!");
	}
	
	void m2() {
		System.out.println("The Logic of Method 2 is here!");
	}
	public static void main(String[] args) {
		AbstractClassAbstractMethod ab1 = new AbstractClassAbstractMethod();
		ab1.Method1();
		ab1.Method2();
		m1();
		ab1.m2();
	}

@Override
void Method1() {
	System.out.println("The real Logic of Method 1 is here!");
}

@Override
void Method2() {
	System.out.println("The real Logic of Method 2 is here!");
	
}

}
