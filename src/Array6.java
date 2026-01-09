public class Array6 {
    public static void main(String[] args) {

        // Initialize array
        int[] arr = {1, 2, 3, 4, 5};

        // Assume first element as minimum
        int min = arr[0];

        // Find minimum element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        // Print result
        System.out.println(min);
    }
}

