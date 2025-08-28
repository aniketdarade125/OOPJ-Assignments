import java.util.Scanner;

class ExamEligibility{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Classes held: ");
		int total = sc.nextInt();
		
		System.out.print("Enter classes attended: ");
		int attended = sc.nextInt();
		
		System.out.print("Medical cause (Y/N): ");
		char cause = sc.next().charAt(0);
		
		double percentage = (attended * 100.0) / total;
		
		if(percentage >= 60 || cause =='Y' || cause == 'y'){
			System.out.print("Student is allowed to sit for the exam.");
		} else{
			System.out.print("Not Allowed");
		}
	}
}