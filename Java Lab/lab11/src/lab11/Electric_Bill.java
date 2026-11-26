package lab11;

public class Electric_Bill {

	public static void main(String[] args) {
		double Totalbill = 1500;
		int UnitsConsumed =10;
		try {
			if(UnitsConsumed==0) {
				throw new ArithmeticException("cannot divde by zero");
			}
			double costPerUnit = Totalbill/UnitsConsumed;
			System.out.println("cost per unit is:"+costPerUnit);
		}
		catch(ArithmeticException e) {
			System.out.println("Error:"+e.getMessage());
		}
		finally {
			System.out.println("Billing process completed");
		}
	}

}
