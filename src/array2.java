public class array2 {
    public static void main(String[] args) {

        // Initialize array
        int[] arr = {10, 20, 30};

        int sum = 0;

        // Calculate sum
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        // Print result
        System.out.println("Sum = " + sum);
    }
}

