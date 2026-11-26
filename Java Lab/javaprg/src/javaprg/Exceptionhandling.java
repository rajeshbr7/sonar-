package javaprg;
import java.util.Scanner;

public class Exceptionhandling {
	public static void main(String[] args) {
		int[] b1= {1,2,3,4};
		try {
			System.out.println(b1[7]);
			}catch(Exception e) {
			
		
		
		int a=0;
		int b;
		Scanner sc=new Scanner(System.in);
		b=sc.nextInt();
		try {
			a=32/b;
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("e");
		}
		System.out.println("Result is:"+a);
		System.out.println("end!");
	}
}
