package task;

import java.util.HashMap;

public class SmallestVowelWindow {
    public static void main(String[] args) {

        String s = "this is an education example";
        s = s.toLowerCase();

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if ("aeiou".indexOf(ch) != -1) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }

            while (map.size() == 5) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                if ("aeiou".indexOf(leftChar) != -1) {
                    map.put(leftChar, map.get(leftChar) - 1);
                    if (map.get(leftChar) == 0) {
                        map.remove(leftChar);
                    }
                }
                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) {
            System.out.println("No window contains all vowels");
        } else {
            System.out.println("Smallest window: " +
                    s.substring(start, start + minLen));
            System.out.println("Length: " + minLen);
        }
    }
}

