import java.util.Scanner;

class  CheckTransaction{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter transaction amount: ");
		int num = sc.nextInt();
		
		if(num > 0){
			System.out.print("deposit transaction.");
		} else if (num < 0){
			System.out.print("Withdrawal transaction.");
		} else{
			System.out.print("NO transaction.");
		}
	}
}