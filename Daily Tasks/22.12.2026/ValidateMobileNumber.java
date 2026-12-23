import java.util.Scanner;

public class ValidateMobileNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a 10-digit mobile number: ");
        String mobile = scanner.nextLine();

        // Starts with 6-9, followed by 9 more digits (total 10 digits)
        if (mobile.matches("[6-9][0-9]{9}")) {
            System.out.println("Valid 10-digit mobile number.");
        } else {
            System.out.println("Invalid mobile number.");
        }

        scanner.close();
    }
}
