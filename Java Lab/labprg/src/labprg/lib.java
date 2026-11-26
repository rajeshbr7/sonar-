package labprg;
class LibraryMember{
	int memberId;
	String memberName;
	
	LibraryMember(){
		this.memberId = memberId;
		this.memberName = memberName;
	}
	
	void displayMemberDetails() {
		System.out.println("Member Id: " + memberId);
		System.out.println("Member Name: " + memberName);
	}
}

class BookIssue extends LibraryMember{
	int bookId;
	int numberofDays;
	double fineperDay;
	
	BookIssue( int bookId, int numberofDays, double fineperDay){
		this.bookId = bookId;
		this.numberofDays = numberofDays;
		this.fineperDay = fineperDay;
	}
	
	void calculateFine() {
		double Total = numberofDays * fineperDay;
		System.out.println("Total Fine = " +Total);
	}
	void displayIssueDetails() {
//  super(memeberId, memberName, bookId, NumberofDays, fineperday);
		super.displayMemberDetails();
	    System.out.println("Book Id : " +bookId);
	    System.out.println("Number of Days: " +numberofDays);
	    System.out.println("Fine per day: " +fineperDay);
	}
	
}
public class lib {
	public static void main(String[] args) {
		
		BookIssue b = new BookIssue();
		
		b.memberId = 20274;
		b.memberName = "Amit";
		b.bookId = 117;
		b.numberofDays = 4;
		b.fineperDay = 15;
	    b.calculateFine();
		b.displayIssueDetails();
	}

}
