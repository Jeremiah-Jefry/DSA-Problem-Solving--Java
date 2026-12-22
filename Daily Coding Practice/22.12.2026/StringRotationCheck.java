import java.util.Scanner;

public class StringRotationCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string (s1): ");
        String s1 = scanner.nextLine();

        System.out.print("Enter second string (s2): ");
        String s2 = scanner.nextLine();

        // Both strings must have the same length, and s2 must appear inside (s1 + s1)
        if (s1.length() == s2.length() && (s1 + s1).contains(s2)) {
            System.out.println("Yes, it is a rotation.");
        } else {
            System.out.println("No, it is not a rotation.");
        }

        scanner.close();
    }
}
