import java.util.Scanner;

class Grades{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter age of Friend 1: ");
		int f1 = sc.nextInt();
		
		if(marks >= 90){
			System.out.print("Grade:A+ ");
		} else if (marks >= 76 && marks <= 89){
			System.out.print("Grade:A ");
		} else if (marks >= 66 && marks <= 75){
			System.out.print("Grade:B+ ");
		} else if (marks >= 51 && marks <= 65){
			System.out.print("Grade:B ");
		} else if (marks >= 36 && marks <= 50){
			System.out.print("Grade:C ");
		} else{
			System.out.print("Fail.");
		}
	}
}