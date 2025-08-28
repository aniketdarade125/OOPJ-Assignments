import java.util.Scanner;

class NumberStatus{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int first = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int second = sc.nextInt();
		
		if(first%2==0 && second%2==0){
			System.out.println("Both numbers are even");
		} 
		else if(first % 2 != 0 && second % 2 != 0){
			System.out.println("Both numbers are odd");
		} 
		else {System.out.println("Numbers are mixed (one even, one odd)"); 
		}
	}
}