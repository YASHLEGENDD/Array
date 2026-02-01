package task;

public class CompareIgnoringSpaces {
    public static void main(String[] args) {

        String s1 = "Hello World";
        String s2 = "HelloWorld";

        s1 = s1.replace(" ", "");
        s2 = s2.replace(" ", "");

        if (s1.equals(s2)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are NOT equal");
        }
    }
}

