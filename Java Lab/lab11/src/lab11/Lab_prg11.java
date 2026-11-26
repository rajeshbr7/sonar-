package lab11;

public class Lab_prg11 implements Runnable {
public void run() {
	for(int i=0;i<=3;i++)
	{
		System.out.println(Thread.currentThread().getName()+":"+i);
		try {
			Thread.sleep(500
					);
		}
		catch(InterruptedException e) {
			System.out.println(e);
		}
	}
}
	public static void main(String[] args) {
		Lab_prg11 obj=new Lab_prg11();
Thread t1= new Thread(obj,"Thread 1");
Thread t2 = new Thread(obj,"Thread 2");
Thread t3 = new Thread(obj,"Thread 3");
t1.start();
t2.start();
t3.start();
	}

}
