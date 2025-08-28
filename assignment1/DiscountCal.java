import java.util.Scanner;

class DiscountCal{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter total purchase amount: ");
		int amount = sc.nextInt();
		
		if(amount > 1000){
			int discount = amount/10;
			System.out.print("Final cost after discount: " + (amount-discount));
		} else{
			System.out.print("Final cost after discount: " + amount);
		}
	}
}