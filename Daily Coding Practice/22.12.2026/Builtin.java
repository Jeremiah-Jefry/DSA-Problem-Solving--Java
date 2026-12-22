public class Builtin {
    public static void main(String[] args) {
        // ================= PART 1: STRING METHODS =================
        String s = "  Hello Java  ";

        // 1. Clean & Measure
        String clean = s.trim(); // "Hello Java"
        System.out.println("Trim: " + clean);
        System.out.println("Length: " + clean.length()); // 10

        // 2. Change Case
        System.out.println("Upper: " + clean.toUpperCase()); // "HELLO JAVA"
        System.out.println("Lower: " + clean.toLowerCase()); // "hello java"

        // 3. Pick Parts
        System.out.println("Char at 1: " + clean.charAt(1)); // 'e'
        System.out.println("Substring: " + clean.substring(6)); // "Java"

        // 4. Search
        System.out.println("Contains 'Java': " + clean.contains("Java")); // true
        System.out.println("Starts with 'He': " + clean.startsWith("He")); // true
        System.out.println("Ends with 'va': " + clean.endsWith("va")); // true
        System.out.println("Index of 'o': " + clean.indexOf('o')); // 4

        // 5. Compare
        System.out.println("Equals: " + clean.equals("hello java")); // false
        System.out.println("Equals Ignore Case: " + clean.equalsIgnoreCase("hello java")); // true

        // 6. Modify & Split
        System.out.println("Replace: " + clean.replace("Java", "World")); // "Hello World"
        System.out.println("Concat: " + clean.concat("!")); // "Hello Java!"

        String[] words = clean.split(" ");
        System.out.println("First word: " + words[0]); // "Hello"
        System.out.println("Second word: " + words[1]); // "Java"

        // ================= PART 2: STRINGBUILDER METHODS =================
        System.out.println("\n--- StringBuilder Methods ---");
        StringBuilder sb = new StringBuilder("Hello");

        // 1. append() - Adds text to the end
        sb.append(" Java");
        System.out.println("After append: " + sb); // Hello Java

        // 2. insert() - Inserts text at a specific index
        sb.insert(5, " World");
        System.out.println("After insert: " + sb); // Hello World Java

        // 3. replace() - Replaces characters from start to end-1
        sb.replace(6, 11, "My");
        System.out.println("After replace: " + sb); // Hello My Java

        // 4. delete() - Removes characters from start to end-1
        sb.delete(5, 8);
        System.out.println("After delete: " + sb); // Hello Java

        // 5. deleteCharAt() - Removes a single character at the index
        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt: " + sb); // HelloJava

        // 6. reverse() - Reverses the entire string
        sb.reverse();
        System.out.println("After reverse: " + sb); // avaJolleH

        // 7. toString() - Converts StringBuilder back into a regular String
        String finalStr = sb.toString();
        System.out.println("Converted to String: " + finalStr); // avaJolleH
    }
}
