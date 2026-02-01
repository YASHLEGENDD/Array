package task;

public class StringRotation {
    public static void main(String[] args) {

        String s1 = "abcd";
        String s2 = "cdab";

        if (s1.length() != s2.length()) {
            System.out.println("Not Rotations");
            return;
        }

        String temp = s1 + s1;

        if (temp.contains(s2)) {
            System.out.println("Strings are rotations");
        } else {
            System.out.println("Not rotations");
        }
    }
}

