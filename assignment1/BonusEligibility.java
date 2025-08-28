import java.util.Scanner;

class BonusEligibility{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter salary: ");
		int salary = sc.nextInt();
		
		System.out.print("Enter years of service: ");
		int service = sc.nextInt();
		
		if(service > 5){
			int Bonus = (int)(salary * 0.05);
			System.out.print("Bonus amount: " + Bonus);
		} else{
			System.out.print("NO Bonus.");
		}
	}
}