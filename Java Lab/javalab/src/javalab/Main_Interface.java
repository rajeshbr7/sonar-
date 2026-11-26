package javalab;
interface Vehicle{
	double MAX_SPEED = 200;
	void start();
	void stop();
	
}
class car implements Vehicle{
	public void start() {
		System.out.println("Car starts");
	}
	public void stop() {
		System.out.println("Car stop");
	}
}
class bike implements Vehicle{
	public void start() {
		System.out.println("bike starts");
	}
	public void stop() {
		System.out.println("bike stop");
	}
}


public class Main_Interface {

	public static void main(String[] args) {
		Vehicle v = new car();
		v.start();
		v.stop();
		Vehicle b = new bike();
		b.start();
		b.stop();
		
		// TODO Auto-generated method stub

	}

}
