package javalab;
interface bank{
	 double getintrest();
	 
}
class sbi implements bank{
	 public double  getintrest() {
		return 8.5;
	}
}
class HDFC implements bank{
	 public double getintrest() {
		return 9;
	}
}
class ICICI implements bank{
	  public double getintrest() {
		 return 8;
	 }
}
public class lab3 {

	public static void main(String[] args) {
		bank b;
		b=new sbi();
		System.out.println("SBI intrestrate"+b.getintrest());
		b=new HDFC();
		System.out.println("hdfc intrestrate"+b.getintrest());
		
		b=new ICICI();
		System.out.println("icici intrestrate"+b.getintrest());
		
		

	}

}