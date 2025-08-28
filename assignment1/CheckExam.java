import java.util.Scanner;

class CheckExam{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter marks: ");
		int marks = sc.nextInt();
		
		if(marks >= 35){
			System.out.print("Student has passed.");
		} else{
			System.out.print("Failed.");
		}
	}
}