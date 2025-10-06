import java.util.*;

public class RemoveDuplicates {
    public static Integer[] removeDuplicates(Integer[] arr) {
        List l = Arrays.asList(arr);
        HashSet<Integer> set = new HashSet<>(l);
        return set.toArray(new Integer[0]);
    }
}