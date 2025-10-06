// Problem 14: Merge Two Sorted Arrays
// Description: Merge two sorted arrays into a single sorted array.
// Algorithm:
// 1. Initialize three pointers: i, j, k.
// 2. Compare elements of both arrays and insert smaller element into result array.
// 3. Copy remaining elements from both arrays.
// 4. Result array contains merged sorted array.
public class MergeSortedArrays {

    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] merged = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        
        while (i < n1) {
            merged[k++] = arr1[i++];
        }

        while (j < n2) {
            merged[k++] = arr2[j++];
        }

        return merged;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8, 10};

        int[] merged = mergeSortedArrays(arr1, arr2);

        // Print merged array
        for (int num : merged) {
            System.out.print(num + " ");
        }
    }
}