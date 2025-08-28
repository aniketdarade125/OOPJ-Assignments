import java.util.Scanner;

class PlusMinus{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter marks: ");
		int marks = sc.nextInt();
		
		if(marks>=85){
			System.out.println("Grade:A");
		} 
		else if(marks<85){
			System.out.println("Grade:A-");
		} 
		else {System.out.println("Invalid!"); }
	}
}