package ab62;

class K2 {
	K2(){
		System.out.println("Constructor 4");
	}
	
	K2(String a){
		this();
		System.out.println("Constructor 3" +" "+ a);
	}		
}

public class K1BothSCTTCS extends K2{
	K1BothSCTTCS(){
		super("Chai");
		//step--> here super(); SCT exists implicitly!
		System.out.println("Constructor 2");
		}
	
	K1BothSCTTCS(int x){
		this();
		//step--> here super(); SCT exists implicitly!
		System.out.println("Constructor 1"+ " " +x);
	}


	public static void main(String[] args) {
		//new K1BothSCTTCS();//-->step1
		new K1BothSCTTCS(20);//-->step2
	}

}
