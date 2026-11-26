package lab_prg9;

import java.util.Scanner;

import SEE.External;
import Cie.Internals;
import Cie.Student_P1;

public class Lab_prg7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of students: ");
		int n = sc.nextInt();
		
		for(int i =0; i<n; i++) {
			System.out.println("\nEnter the student details:");
			System.out.print("USN:");
			String usn = sc.next();
			System.out.print("Name:");
			String name = sc.next();
			System.out.print("Sem:");
			int sem = sc.nextInt();
			
			External s = new External(usn, name, sem);
			Internals in = new Internals();
			
			int[] cie = new int[5];
			int[] see = new int[5];
			
			System.out.println("Enter the CIE marks for 5 subjects:");
			for(int j=0; j<5; j++)
				cie[j] = sc.nextInt();
			
			System.out.println("Enter the SEE marks for 5 subjects:");
			for(int j=0; j<5; j++)
				see[j] = sc.nextInt();
			
			in.getCie(see);
			s.getSEE(see);
			
			System.out.println("\nUSN:" +s.usn);
			System.out.println("\nName:" +s.name);
			System.out.println("\nSemester:" +s.sem);
			System.out.println("Course\tCIE\tSEE\tFinal");
			
			for(int j=0; j<5; j++) {
				int finalMarks = in.cie[j] + s.see[j];
				System.out.println((j+1) + "\t" + 
				in.cie[j] + "\t" + s.see[j] + "\t" + finalMarks);
			}
			
			
			
		}
	}

}
