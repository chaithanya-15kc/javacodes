package ab62;

//SCS is calling --> non parameterized Constructor -- both implicitly(Don't write) and explicitly(write it).
//class P1 {
//	P1(){//non static non parameterized constructor
//		//super();//here super() statement is explicitly present
//		System.out.println("Non Parameter Constructor 1");
//	}
//	
//}

class P2 {
	P2(){
		//here super() statement is implicitly present
		System.out.println("Non Parameter Constructor 2");
	}
	
}

public class SCSNonParameterConst extends P2{
	
	SCSNonParameterConst(){
		//here super() statement is implicitly present
		System.out.println("Non Parameter Constructor 3");
	}

	public static void main(String[] args) {
		
		new SCSNonParameterConst();
	}

}
