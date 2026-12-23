import java.util.Scanner;

public class CountSpecialCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        int specialCount = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            boolean isLetter = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
            boolean isDigit = (ch >= '0' && ch <= '9');
            boolean isSpace = (ch == ' ');

            if (!isLetter && !isDigit && !isSpace) {
                specialCount++;
            }
        }

        System.out.println("Number of special characters: " + specialCount);
        scanner.close();
    }
}
