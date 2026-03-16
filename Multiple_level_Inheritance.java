package ab62;
//Program for multiple level inheritance

interface I1{
	void method1();//super class has --->interface1
}

interface I2{
	void method2();//super class has --->interface2
}


public class Multiple_level_Inheritance implements I1, I2 {//subclass has --->class

	public static void main(String[] args) {
		Multiple_level_Inheritance ml = new Multiple_level_Inheritance();
		ml.method1();
		ml.method2();

	}

	@Override
	public void method2() {
		System.out.println("Real Logic of Method2");
	}

	@Override
	public void method1() {
		System.out.println("Real Logic of Method1");
	}

}
