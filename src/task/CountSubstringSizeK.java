package task;

public class CountSubstringSizeK {
    public static void main(String[] args) {

        String str = "abcde";
        int k = 3;

        int count = 0;

        for (int i = 0; i <= str.length() - k; i++) {
            count++;
            System.out.println(str.substring(i, i + k));
        }

        System.out.println("Total substrings of size " + k + " = " + count);
    }
}

