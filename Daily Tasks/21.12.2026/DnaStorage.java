import java.util.*;

class DnaStorage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            StringBuilder result = new StringBuilder();

            char[] dna = { 'A', 'T', 'C', 'G' };

            for (int i = 0; i < n; i += 2) {

                int first = s.charAt(i) - '0';
                int second = s.charAt(i + 1) - '0';

                int index = first * 2 + second;

                result.append(dna[index]);
            }

            System.out.println(result);
        }

        sc.close();
    }
}