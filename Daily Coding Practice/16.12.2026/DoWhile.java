import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i;

        do {
            System.out.print("Enter an even number: ");
            i = scanner.nextInt();

            if (i % 2 != 0) {
                System.out.println(i + " is odd. Please try again.");
            }
        } while (i % 2 != 0);

        System.out.println("Success! " + i + " is an even number.");
        scanner.close();
    }
}
