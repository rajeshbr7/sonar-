package Cie;

public class Internals {
	public int[] cie = new int[5];
	
	public void getCie(int[] marks) {
		for(int i=0; i<5; i++) {
			cie[i] = marks[i];
		}
	}

}
