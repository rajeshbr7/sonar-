package lab11;

public class Thread_Exe extends Thread {
public void run() {
	System.out.println("Thread is Running...");
}
	public static void main(String[] args) {
	Thread_Exe t=new Thread_Exe();
	t.start();
	}

}
