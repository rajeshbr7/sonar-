package SEE;

import Cie.Student_P1;

public class External extends Student_P1{
	public int[] see = new int[5];
	
	public External(String usn, String name, int sem) {
		super(usn , name, sem);
	}
	
	public void getSEE(int[] marks) {
		for(int i=0; i<5; i++)
			see[i] = marks[i];
	}
}

