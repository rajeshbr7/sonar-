package lab11;
import java.util.*;
public class BillingApp {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
try {
	System.out.println("Enter total Bill Amount:");
	double bill= sc.nextInt();
	System.out.println("Enter discount(%):");
	double discount = sc.nextInt();
	if(discount<0) {
		throw new ArithmeticExpression("Invalid discount");
	}
}

	}

}
