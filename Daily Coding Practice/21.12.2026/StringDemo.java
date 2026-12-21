public class StringDemo {
    public static void main(String[] args) {

        String s1 = "Hello";

        String s2 = "Hello";

        String s3 = new String("Hello");

        String s4 = new String("Hello");

        System.out.println("1 == 2 : " + (s1 == s2));
        System.out.println("2 == 3 : " + (s2 == s3));
        System.out.println("3 == 4 : " + (s3 == s4));
        System.out.println("4 == 1 : " + (s4 == s1));

        System.out.println("1 .equals 2 : " + s1.equals(s2));
        System.out.println("2 .equals 3 : " + s2.equals(s3));
        System.out.println("3 .equals 4 : " + s3.equals(s4));
        System.out.println("4 .equals 1 : " + s4.equals(s1));

    }
}
