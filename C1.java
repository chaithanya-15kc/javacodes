package ab62;

class C3 {//Constructor 3
	C3(String c, int x, char y){//non static constructor
		System.out.println("Constructor 3-->"+ c + "," + x + ","+y);
	}
}

class C2 extends C3{//Constructor 2
	C2(int b){//non static, parameterized constructor
		super("Chai", 200, 'V');
		System.out.println("Constructor 2-->"+ b);
	}
}

public class C1 extends C2{//constructor 1 

	C1(int a){//non static parameterized constructor
		super(200);
		System.out.println("Constructor 1-->"+ a);
	}
	public static void main(String[] args) {
		// Constructor Calling Statement for Non Parameterized Method
		new C1(10);
	}

}
