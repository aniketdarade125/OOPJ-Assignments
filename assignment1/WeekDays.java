import java.util.Scanner;

class WeekDays{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter day number(1-7): ");
		int num = sc.nextInt();
		
		switch(num){
			case 1:
			System.out.print("Day is monday");
			break;
			
			case 2:
			System.out.print("Day is tuesday");
			break;
			
			case 3: 
			System.out.print("Day is wenesday");
			break;
			
			case 4:
			System.out.print("Day is Thursday");
			break;
			
			case 5: 
			System.out.print("Day is friday");
			break;
			
			case 6: 
			System.out.print("Day is saturday");
			break;
			
			case 7: 
			System.out.print("Day is sunday");
			break;
		}

	}
}