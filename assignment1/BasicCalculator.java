import java.util.Scanner;

class BasicCalculator{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number: ");
		int first = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int second = sc.nextInt();
		
		System.out.print("Enter operator (+, -, *, /): ");
		char operator = sc.next().charAt(0);
		
		if (operator == '+') {
            System.out.println("Result: " + (first + second));
        } else {
            if (operator == '-') {
                System.out.println("Result: " + (first - second));
            } else {
                if (operator == '*') {
                    System.out.println("Result: " + (first * second));
                } else {
                    if (operator == '/') {
                        if (second != 0) {
                            System.out.println("Result: " + (first / second));
                        } else {
                            System.out.println("Division by zero not allowed.");
                        }
                    } else {
                        System.out.println("Invalid operator!");
                    }
                }
            }
        }

	}
}