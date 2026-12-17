import java.util.Scanner;

public class UserArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        int evenSum = 0;
        int oddSum = 0;

        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("\nArray elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print(numbers[i] + " ");

            if (numbers[i] % 2 == 0) {
                evenSum += numbers[i];
            } else {
                oddSum += numbers[i];
            }
        }

        System.out.println("\nSum of even values: " + evenSum);
        System.out.println("Sum of odd values: " + oddSum);

        scanner.close();
    }
}
