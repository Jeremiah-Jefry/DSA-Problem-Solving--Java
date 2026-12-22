import java.util.*;

class ValidAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();

            int[] freq = new int[26];

            if (s1.length() != s2.length()) {
                System.out.println("NO");
                continue;
            }

            for (int i = 0; i < s1.length(); i++) {
                freq[s1.charAt(i) - 'a']++;
                freq[s2.charAt(i) - 'a']--;
            }

            boolean isAnagram = true;

            for (int i = 0; i < 26; i++) {
                if (freq[i] != 0) {
                    isAnagram = false;
                    break;
                }
            }

            System.out.println(isAnagram ? "YES" : "NO");
        }

        sc.close();
    }
}