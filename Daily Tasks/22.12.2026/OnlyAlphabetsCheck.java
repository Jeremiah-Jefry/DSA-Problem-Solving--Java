import java.util.Scanner;

public class OnlyAlphabetsCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        boolean onlyAlphabets = !str.isEmpty();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))) {
                onlyAlphabets = false;
                break;
            }
        }

        System.out.println("Contains only alphabets: " + onlyAlphabets);
        scanner.close();
    }
}
