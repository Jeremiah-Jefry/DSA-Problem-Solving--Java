import java.util.Scanner;

public class OnlyNumbersCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        boolean onlyNumbers = !str.isEmpty();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < '0' || ch > '9') {
                onlyNumbers = false;
                break;
            }
        }

        System.out.println("Contains only numbers: " + onlyNumbers);
        scanner.close();
    }
}
