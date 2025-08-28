import java.util.Scanner;
import java.util.Arrays;

public class SortThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[3];
        System.out.print("Enter numbers: ");
        for (int i = 0; i < 3; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.print("Ascending order: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(arr[i]);
            if (i < 2) System.out.print(", ");
        }

    }
}