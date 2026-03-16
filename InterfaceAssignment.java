package ab62;

interface IF1 {
	//2  abstract methods in interface
	void AM1();//abstract method inside interface is not specifying the word abstract  
	void AM2();
}


public abstract class InterfaceAssignment extends CC1{
    // abstract class having --->2 Abstract methods
	abstract void AM3();
	abstract void AM4();
	
	//2 concrete method in class
	void CM1() {
		System.out.println("This is Concrete method--> M1");
	}
	
	static void CM2() {
		System.out.println("This is Concrete method--> M2");
	}
	public static void main(String[] args) {
		CC1 A2 = new CC1();
		A2.AM1();
		A2.AM2();
		A2.CM3();
		A2.CM4();

	}
	
	@Override
	public void AM1() {
		System.out.println("This is Real logic--> AM1");
		
	}

	@Override
	public void AM2() {
		System.out.println("This is Real logic--> AM2");
		
	}

}

class CC1 implements IF1{
	void CM3() {
		System.out.println("This is Concrete method--> CM3");
	}
	
	void CM4() {
		System.out.println("This is Concrete method--> CM4");
	}

	@Override
	public void AM1() {
		System.out.println("This is Real logic--> AM1");
		
	}

	@Override
	public void AM2() {
		System.out.println("This is Real logic--> AM2");
		
	}
}


