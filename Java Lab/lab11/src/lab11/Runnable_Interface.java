package lab11;

public class Runnable_Interface implements Runnable{
public void run() {
	System.out.println("Thread is Running...");
}
	public static void main(String[] args) {
		Runnable_Interface r = new Runnable_Interface();
		Thread t= new Thread(r);
		t.start();
	}

}
