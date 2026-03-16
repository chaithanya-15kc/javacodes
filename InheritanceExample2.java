package ab62;

class ParentClassA {
	static void LaunchBrowser() {
		System.out.println("Launching browser");
	}
}



public class InheritanceExample2 extends ParentClassA {
	
	static void addToCart() {
		System.out.println("add to cart");
	}

	public static void main(String[] args) {
		LaunchBrowser();
		addToCart();
		
	}

}
