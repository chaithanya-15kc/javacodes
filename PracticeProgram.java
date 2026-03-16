package ab62;

public class PracticeProgram {
	
	PracticeProgram(int a){//Constructor
	  int c = a+10;
	  System.out.println("Constructor method--->" + c);		
	}
	
	static void add(int s, int t) {//Static method
		int u = s+t;
		System.out.println("static method-->" + u);	
	}
	
	void sub(int x, int y) {//Non static method
		int z= x+y;
		System.out.println("non static method-->" + z);	
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PracticeProgram pr = new PracticeProgram(10);//Object
		new PracticeProgram(10);//Contructor 2
		pr.sub(20, 30);
		add(20,30);
	}

}
