package ab62;

public class NonStaticMethod {
	//Non static Method inside same class and package
	void login()
	{
		System.out.println("Login non static method");
	}
	void logout()
	{
		System.out.println("Logout non static method");
	}
	void searching()
	{
		System.out.println("searching non static method");
	}
	
	public static void main(String[] args) {
		//Non static method of same class
		NonStaticMethod sc = new NonStaticMethod();
		sc.login();
		sc.logout();
		sc.searching();
		
		//Non Static Method from different class within the package
		NonStaticMethodOtherClass m1 = new NonStaticMethodOtherClass();
        m1.add();
        m1.sub();
     
	}

}
