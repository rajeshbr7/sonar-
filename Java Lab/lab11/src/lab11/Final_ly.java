package lab11;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Final_ly {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
try {
	System.out.println("enter an integer");
	int n = sc.nextInt();
	System.out.println("Number="+n);
}
catch(InputMismatchException e) {
	System.out.println("Invalid Input! Enter an integer");
}
finally {
	System.out.println("Finally Block executed");
	sc.close();
}
	}

}
