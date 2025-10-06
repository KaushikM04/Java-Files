public class FindMinElement {
    public static int findMin(int[] arr) {
        int min = arr[0]; // Initialize min with the first element

        // Iterate from the second element to the end of the array
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; // Update min if a smaller element is found
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] numbers = { 4, 7, 1, 8, 10 };
        System.out.println("The minimum element is: " + findMin(numbers)); // Output: 1
    }
}