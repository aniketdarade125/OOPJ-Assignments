import java.util.Scanner;

class LuckyNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 4-digit number: ");
		int num = sc.nextInt();
		
		int d1 = num / 1000; 
        int d2 = (num / 100) % 10;
        int d3 = (num / 10) % 10;
        int d4 = num % 10;
		
		if(d1+d2 == d3+d4){
			System.out.print("lucky number.");
		} else {System.out.print("Not a lucky number.");}
		
	}
}