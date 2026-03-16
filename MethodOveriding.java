package ab62;

//To avoid Method being overridden
class BaseClass {
	
	void login(){
		System.out.println("Login using Email!");
	}
	
}

public class MethodOveriding extends BaseClass {
	
	void login() {
		System.out.println("Login using Mobile No!");
	}

	public static void main(String[] args) {
		
		MethodOveriding l1 = new MethodOveriding();
		l1.login();
		//l1.login();
	}

}
