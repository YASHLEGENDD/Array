package task;

import java.util.HashSet;

public class LongestUniqueSubString {
    public static void main(String[] args) {

        String str = "abcabcbb";

        HashSet<Character> set = new HashSet<>();

        int left = 0, right = 0;
        int maxLength = 0;
        String longest = "";

        while (right < str.length()) {

            if (!set.contains(str.charAt(right))) {
                set.add(str.charAt(right));
                right++;

                if (set.size() > maxLength) {
                    maxLength = set.size();
                    longest = str.substring(left, right);
                }
            } else {
                set.remove(str.charAt(left));
                left++;
            }
        }

        System.out.println("Longest substring: " + longest);
        System.out.println("Length: " + maxLength);
    }
}

