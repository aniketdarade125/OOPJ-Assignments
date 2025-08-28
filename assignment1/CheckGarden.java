import java.util.Scanner;

class CheckGarden{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter length: ");
		int length = sc.nextInt();
		
		System.out.print("Enter breadth: ");
		int breadth = sc.nextInt();
		
		if(length == breadth){
			System.out.print("Square garden.");
		} else{
			System.out.print("rectangular garden.");
		}
	}
}