// Problem 13: Count Frequency of Elements
// Description: Count the frequency of each element in an integer array.
// Algorithm:
// 1. Use a HashMap to store frequency of each element.
// 2. Traverse the array, increment count for each element.
// 3. After traversal, the map contains frequency of all elements.
import java.util.HashMap;
import java.util.Map;

public class FrequencyCount {

    public static void main(String[] args) {
        int[] arr = {3, 46, 32, 10, 3, 56, 32, 3};

        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}