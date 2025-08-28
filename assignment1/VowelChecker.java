import java.util.Scanner;

class VowelChecker{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		if (Character.isLetter(ch)) {
            ch = Character.toLowerCase(ch);
			if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u'){
				System.out.print("Vowel");
				
			} else {System.out.print("Consonant");} 
			}
	}
}