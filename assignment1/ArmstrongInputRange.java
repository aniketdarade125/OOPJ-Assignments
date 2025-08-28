import java.util.Scanner;
class ArmstrongInputRange {
    public static void main(String[] args) {
        System.out.println("Enter Armstrong numbers Range");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter starting range: ");
		int start = sc.nextInt();
		
		System.out.println("Enter ending range: ");
		int end = sc.nextInt();
		
		for(int i=start; i<=end; i++){
			int original = i;
			int sum=0;
			int temp=i;
			
			while(temp>0){
				int digit=temp%10;
				sum = sum + (digit*digit*digit);
				temp=temp/10;
			}
			if (sum == original) {
                System.out.println(original);
            }
		}
	}
}