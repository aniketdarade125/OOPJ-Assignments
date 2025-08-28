import java.util.Scanner;

class DaysInMonth{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter month number(1-12): ");
		int num = sc.nextInt();
		
		if(num ==1 || num ==3 || num ==5 || num ==7 || num ==8 || num ==9 || num ==10 ){
			System.out.print("31 days");
		} else if(num ==4 || num ==6 || num ==9 || num ==11){
			System.out.print("30 days");
		} 
		 else if (num == 2){
			System.out.print("28 or 29 days");
			}
		else {System.out.print("invalid");};

	}
}