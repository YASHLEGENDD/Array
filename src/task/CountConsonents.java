package task;

public class CountConsonents {
    public static void main(String[] args) {

        String str = "education";
        str = str.toLowerCase();

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {  
                if (ch != 'a' && ch != 'e' && ch != 'i'
                        && ch != 'o' && ch != 'u') {
                    count++;
                }
            }
        }

        System.out.println("Consonant count = " + count);
    }
}
