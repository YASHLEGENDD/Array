package task;

public class StringPermutation {
    public static void main(String[] args) {

        String s1 = "abc";
        String s2 = "bca";

        if (s1.length() != s2.length()) {
            System.out.println("Not a permutation");
            return;
        }

        int[] freq = new int[256]; 

        for (char ch : s1.toCharArray()) freq[ch]++;
        for (char ch : s2.toCharArray()) freq[ch]--;

        for (int count : freq) {
            if (count != 0) {
                System.out.println("Not a permutation");
                return;
            }
        }

        System.out.println("Permutation");
    }
}

