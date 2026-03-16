package ab62;

//Method Overriding with the use of super keyword
class ParentClass1 {
	void login() {
		System.out.println("Login using Email!");
	}
}

public class MethodOverriding2 extends ParentClass1 {
	void login() {
		System.out.println("Login using Mobile no!");
		super.login();//super keyword is used to call a parent class method implementation!
	}

	public static void main(String[] args) {
		MethodOverriding2 l1 = new MethodOverriding2();
		l1.login();
		
	}
	

}
