public class Array5 {
    public static void main(String[] args) {

        // Initialize array
        int[] arr = {1, 2, 3, 4, 5};

        // Assume first element as maximum
        int max = arr[0];

        // Find maximum element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Print result
        System.out.println(max);
    }
}

