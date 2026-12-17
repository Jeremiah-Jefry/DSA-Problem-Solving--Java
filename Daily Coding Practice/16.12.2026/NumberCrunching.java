import java.util.Scanner;

public class NumberCrunching {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = scanner.nextInt();

        int temp = Math.abs(num); // Handle negative numbers cleanly

        // Special case: 0 has 1 digit
        if (temp == 0) {
            System.out.println("Number of digits: 1");
            System.out.println("Digits separately: 0");
            scanner.close();
            return;
        }

        // Step 1: Count digits and find the highest place value divisor
        int count = 0;
        int divisor = 1;
        int copy = temp;

        while (copy > 0) {
            copy /= 10;
            count++;
            if (copy > 0) {
                divisor *= 10; // e.g., for 4589, divisor becomes 1000
            }
        }

        System.out.println("Number of digits in " + num + " is: " + count);
        System.out.print("Digits separately: ");

        // Step 2: Extract and print each digit from left to right
        while (divisor > 0) {
            int digit = temp / divisor; // Gets the leftmost digit
            System.out.print(digit + " ");
            temp %= divisor; // Removes the leftmost digit
            divisor /= 10; // Moves to the next place value
        }

        scanner.close();
    }
}
