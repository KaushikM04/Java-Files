public class EvenOddCount {

    public static void main(String[] args) {
        int[] arr = {1, 20, 60, 31, 75, 40, 80, 5, 12}; // Example array
        int evenCount = 0;
        int oddCount = 0;

        // Iterate through each element of the array
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element is even or odd
            if (arr[i] % 2 == 0) {
                evenCount++; // Increment even count if even
            } else {
                oddCount++; // Increment odd count if odd
            }
        }

        // Print the final counts
        System.out.println("Number of even elements: " + evenCount);
        System.out.println("Number of odd elements: " + oddCount);
    }
}