import java.util.*;

class Titlecase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {
            String s = sc.nextLine();

            String[] words = s.split(" ");
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < words.length; i++) {
                String word = words[i];

                boolean acronym = true;

                for (int j = 0; j < word.length(); j++) {
                    if (!Character.isUpperCase(word.charAt(j))) {
                        acronym = false;
                        break;
                    }
                }

                if (!acronym) {
                    word = word.substring(0, 1).toUpperCase()
                            + word.substring(1).toLowerCase();
                }

                if (i > 0) {
                    result.append(" ");
                }

                result.append(word);
            }

            System.out.println(result);
        }

        sc.close();
    }
}