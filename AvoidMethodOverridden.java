package ab62;

//To avoid Method being overridden - by making parent class method as final
class BaseClass1 {
	
	final void login(){
		System.out.println("Login using Email!");
	}
	
}

public class AvoidMethodOverridden extends BaseClass1{
	void loginToMobile() {//and changing different child class method
		System.out.println("Login using Mobile No!");
	}

	public static void main(String[] args) {
		AvoidMethodOverridden l1 = new AvoidMethodOverridden();
		l1.loginToMobile();
		l1.login();
		//l1.login();

	}

}
