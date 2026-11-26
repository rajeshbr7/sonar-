import java.util.Scanner;
import cie.Intrnals;
import see.Extenal;
public class Main {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of student: ");
		int n = sc.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("\nEnter details of Student "+(i+1));
			System.out.println("Enter USN: ");
			String usn = sc.next();
			System.out.println("Enter Name: ");
			String name=sc.next();
			System.out.println("Enter Semester: ");
			int sem=sc.nextInt();
			Extenals s=new Extenals(usn,name,sem);
			Intrnals in=new Intrnals();
			
			int imarks[]=new int[5];
			int emarks[]=new int[5]
			
		}
	}

}
