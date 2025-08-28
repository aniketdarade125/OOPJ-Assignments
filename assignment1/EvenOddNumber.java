import java.util.Scanner;

class EvenOddNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter locker number:  ");
		int num = sc.nextInt();
		
		if(num % 2 == 0){
			System.out.print("Even locker number.");
		} else{
			System.out.print("Odd locker number.");
		}
	}
}