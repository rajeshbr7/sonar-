package javalab;
interface Employee{
	double calculateSalary();
}
class Teacher implements Employee{
	double basicpay,allowance;
	Teacher(double bp,double al){
		basicpay=bp;
		allowance=al;
	}
	public double calculateSalary() {
		return basicpay+allowance;
	}
}
	class Clerk implements Employee{
		double basicpay,hra;
		Clerk(double bp,double h){
			basicpay=bp;
			hra=h;
		}
		public double calculateSalary() {
			return basicpay+hra;
		}
		
	}


public class CollegeApplicatiion {

	public static void main(String[] args) {
		Employee e1 = new Teacher(45000,5000);
		Employee e2 = new Clerk(45000,2000);
		System.out.println("TEACHER SALARY "+e1.calculateSalary());
		System.out.println("CLERKSALARY "+e2.calculateSalary());
	}

}
