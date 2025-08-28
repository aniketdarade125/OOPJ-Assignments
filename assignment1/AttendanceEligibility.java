import java.util.Scanner;

class AttendanceEligibility{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter classes attended: ");
		int attended = sc.nextInt();
		
		if(attended >= 75){
			System.out.print("Student is allowed to sit for the exam. ");
		} else{
			System.out.print("Not Allowed");
		}
	}
}