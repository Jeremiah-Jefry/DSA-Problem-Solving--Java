public class alpha {
    public static void main(String[] args) {
        char c = 'x';
        if (c >= 48 && c <= 57) {
            System.out.println("Number");
        } else if (c == 32) {
            System.out.println("Space");
        } else if ((c >= 65 && c <= 90) || (c >= 97 && c <= 122)) {
            System.out.println("Alphabet");
        } else
            System.out.println("Invalid Input");
    }
}
