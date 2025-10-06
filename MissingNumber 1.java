// Problem 15: Find Missing Number
// Description: Given an array containing n distinct numbers from 0 to n, find the missing number.
// Algorithm:
// 1. Compute expected sum = n*(n+1)/2
// 2. Compute actual sum by traversing array.
// 3. Missing number = expected sum - actual sum.
public class MissingNumber {

    public static int findMissingNumber(int[] arr) {
        int n = arr.length;
        int expectedSum = (n + 1) * n / 2; 
        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 3, 4}; 
        int missing = findMissingNumber(arr);
        System.out.println("Missing number is: " + missing);
    }
}