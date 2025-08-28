import java.util.Scanner;

class CustomMessages{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number: ");
		int num = sc.nextInt();
		
		boolean divisible = false;
		
		if(num%2==0){
			System.out.println("Divisible by 2 ");
			divisible = true;
		} 
		if(num%3==0){
			System.out.println("Divisible by 3 ");
			divisible = true;
		} 
		if(num%5==0){
			System.out.println("Divisible by 5");
			divisible = true;
		} 
		
		if(!divisible){ 
		System.out.println("Not divisible by 2, 3, or 5");
		}
	}
}