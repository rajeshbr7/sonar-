package see;
import cie.Student;

public class Extenal extends Student {
	public int external[]=new int[5];
	public Extenal(String usn, String name,int semester)
	{
		super(usn,name,semester);
	}
	public void getExternal(int marks[]) {
		for(int i=0;i<5;i++) {
			external[i]=marks[i];
		}
	}

}
