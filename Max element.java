// Problem 1: Find Maximum Element in an Array
// Description: Given an integer array, find and return the maximum element.
// Algorithm:
// 1. Initialize a variable 'max' with the first element of the array.
// 2. Traverse the array from start to end.
// 3. For each element, if it is greater than 'max', update 'max'.
// 4. After traversal, 'max' will hold the largest element.
public class MaxElementFinder {
    public static int findMax(int[] arr) {
        int max = arr[0]; // Assume the first element is the maximum
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // Update max if a larger element is found
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] numbers = {12, 5, 89, 34, 7, 99, 21};
        int maxNumber = findMax(numbers);
        System.out.println("The maximum element is: " + maxNumber); // Output: The maximum element is: 99
    }
}