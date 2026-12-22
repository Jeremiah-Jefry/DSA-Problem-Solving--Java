import java.util.Scanner;

public class ToggleCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        String toggled = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                // Subtract 32 from ASCII value to convert lowercase to UPPERCASE
                toggled += (char) (ch - 32);
            } else if (ch >= 'A' && ch <= 'Z') {
                // Add 32 to ASCII value to convert UPPERCASE to lowercase
                toggled += (char) (ch + 32);
            } else {
                // Keep spaces, digits, or symbols unchanged
                toggled += ch;
            }
        }

        System.out.println("Toggled string: " + toggled);
        scanner.close();
    }
}
