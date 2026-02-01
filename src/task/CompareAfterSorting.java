package task;

import java.util.Arrays;

public class CompareAfterSorting {
    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        s1 = s1.replaceAll("\\s+", "").toLowerCase();
        s2 = s2.replaceAll("\\s+", "").toLowerCase();

        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();

        if (a1.length != a2.length) {
            System.out.println("Strings are NOT equal");
            return;
        }

        Arrays.sort(a1);
        Arrays.sort(a2);

        if (Arrays.equals(a1, a2)) {
            System.out.println("Strings are equal after sorting");
        } else {
            System.out.println("Strings are NOT equal after sorting");
        }
    }
}

