package ab62;

//using TCS --> we can achieve Constructor Chaining(To call 1 constructor from another within the same class)
public class TCSConstructor {
//	TCSConstructor(int x, int y){
//		System.out.println("Constructor 1-->"+ x + ","+y);
//	}
//	TCSConstructor(int a){
//		this(100, 200);
//		System.out.println("Constructor 2-->"+ a);
//	}
//	TCSConstructor(boolean b){
//		this(100);//This Calling Statement
//		System.out.println("Constructor 3-->"+b);
//	}
//	TCSConstructor(double z){
//		this(true);
//		System.out.println("Constructor 4-->"+ z);
//	}
	TCSConstructor(int a){
		System.out.println("Constructor 7--> parameter");
	}
//	TCSConstructor(){
//		this(20);
//		System.out.println("Constructor 6--> No parameter");
//	}
	TCSConstructor(char x){
		this(20);
		System.out.println("Constructor 5-->"+ x);
	}
	TCSConstructor(){
		this('A');
		System.out.println("Constructor 6--> No parameter");
	}
	public static void main(String[] args) {
		// TCS for (parameter / non parameterized) constructors
		new TCSConstructor();

	}

}
