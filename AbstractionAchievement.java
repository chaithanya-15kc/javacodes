package ab62;

abstract class AbstractP1{//0 - 100% Abstraction
	abstract void signup();//30% abstraction
	abstract void method1();//abstract method
	static void login() {//static method
		System.out.println("Exposing login logic to 3rd party");
	}
	void logout() {//non static method
		System.out.println("Exposing logout logic to 3rd party");
	}
	AbstractP1(){//constructor
		System.out.println("Exposing constructor logic to 3rd party");
	}
}

abstract class AbstractP2 extends AbstractP1{//100% Abstraction (abstract class)
	abstract void signIn();//abstract method
	abstract void logIn();//abstract method
}

public class AbstractionAchievement extends AbstractP2{

	public static void main(String[] args) {
	//	new AbstractionAchievement();
		AbstractionAchievement ab = new AbstractionAchievement();
		ab.signIn();
		ab.logIn();
		login();
		ab.signup();
		ab.method1();
		ab.logout();
	}

	@Override
	void signIn() {
		System.out.println("Actual Logic for SignIn");	
	}

	@Override
	void logIn() {
		System.out.println("Actual Logic for Login");		
	}

	@Override
	void signup() {
		System.out.println("Actual Logic for Signup");		
		
	}

	@Override
	void method1() {
		System.out.println("Actual Logic for method1");	
		
	}
	
}
