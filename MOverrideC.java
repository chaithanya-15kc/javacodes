package ab62;

public class MOverrideC extends MOverrideP {
	
	void signIn(int a) {
		super.signIn(100);
		System.out.println("Method override---> child class --"+ a);
	}
	
	void LogIn() {
		super.LogIn();
		System.out.println("Method override---> Login Child class");
	}

	public static void main(String[] args) {
		MOverrideC MO = new MOverrideC();
		MO.signIn(100);
		MO.LogIn();

	}

}
