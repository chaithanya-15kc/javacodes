package ab62;

import java.util.Scanner;

public class AssertKeyword {

	public static void main(String[] args) {
		System.out.println("Welcome to HDFC Bank: please enter your PIN");
        @SuppressWarnings("resource")
		Scanner s1=new Scanner(System.in);
        int pin = s1.nextInt();
        assert pin==1234:"Sorry your PIN doesnt match-, please take your card";
      //  assert 9<2:"Sorry your PIN doesnt match-, please take your card";
        System.out.println("Please enter how much you wish to withdraw?");

	}

}
