public class Array4 {
    public static void main(String[] args) {

        // Initialize array
        int[] arr = {1, 2, 3, 4, 5};

        int oddCount = 0;

        // Count odd numbers
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                oddCount++;
            }
        }

        // Print result
        System.out.println("Odd Count = " + oddCount);
    }
}

