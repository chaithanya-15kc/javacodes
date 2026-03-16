package ab62;

//SCS calling non parameterized Constructor -- only written in explicitly(write it).
//class Con1 {
//	Con1(int a, String s, boolean b){
//		System.out.println("Parameterized Constructor 1-->"+ a + "," +s+","+ b);
//	}
//}

class Con2 {
	Con2(int b, int c){
		//super(500, "Chai", true);//SCS explicitly present here
		System.out.println("Parameterized Constructor 2-->"+ b + c);
	}
}

public class SCSParamConstructor extends Con2 {//once we do extends then we can call SCS
	
	SCSParamConstructor(int c, String x) { 
		super(100, 20);//SCS explicitly present here
		System.out.println("Parameterized Constructor 3-->" + c);
	}

	public static void main(String[] args) {
		new SCSParamConstructor(20,"Mahe");
	}

}
