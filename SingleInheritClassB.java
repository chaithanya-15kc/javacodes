package ab62;

//Single Level Inheritance - Sub class / Child class
public class SingleInheritClassB extends SingleInheritClassA {
	
	static void addToCart() {
		System.out.println("Class B adding cart");
	}
	
public static void main(String[] args) {
		launchBrowser();
		addToCart();
		closeBrowser();
	}
}
