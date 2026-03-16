package ab62;
//Single-Level Inheritance (Single Sub class inherits properties from single Super class)
class ParentClass
{
	static void launchBrowser() 
	{
		System.out.println("launching chrome browser");
	}
}


public class InheritanceExampleChildClass extends ParentClass{	 
	
	static void addToCart()
	{
		System.out.println("Adding Product to cart");
	}
	
	 public static void main(String[] args) {
		launchBrowser();
		addToCart();
		
	}
}
