package ab62;

public class ThisKeywordProgram {
	//Program to assign the value of Local variable to Global variable using 'this' keyword
	int empId; //instance variable are (Global non static in nature)
	String empname;//--->global variable 'empname' can be initialized by its default value
	double sal;
	void empDetails(int empId, String empname, double sal) {
		this.empId=empId;
		this.empname=empname;
		this.sal=sal;
		System.out.println("Employee Id --->" + empId);
		System.out.println("Employee name --->" + empname);
		System.out.println("Employee salary --->" + sal);
	}

	public static void main(String[] args) {
		ThisKeywordProgram d1 = new ThisKeywordProgram();
		d1.empDetails(20, "Chaithanya", 50000);
		System.out.println(d1.empId);
		System.out.println(d1.empname);
		System.out.println(d1.sal);

	}

}
