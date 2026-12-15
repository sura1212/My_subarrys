
import java.util.*;

public class Task18 {
    public static void main(String[] args) {
        int[] arr = {4, 2, -3, 1, 6};

        HashSet<Integer> set = new HashSet<>();
        int sum = 0;
        boolean found = false;

        set.add(0);

        for (int num : arr) {
            sum += num;

            if (set.contains(sum)) {
                found = true;
                break;
            }

            set.add(sum);
        }

        System.out.println(found);
    }
}
