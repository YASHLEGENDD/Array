public class Array7 {
    public static void main(String[] args) {

        // Initialize array
        int[] arr = {1, 2, 3, 4, 5};

        // Print elements at even index positions
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

