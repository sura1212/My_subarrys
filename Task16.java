
import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE;
        int maxSum = arr[0];

        for (int i = 1; i < n; i++) {

            int temp = noDelete;

            oneDelete = Math.max(temp, oneDelete + arr[i]);

            noDelete = Math.max(arr[i], temp + arr[i]);

            maxSum = Math.max(maxSum,
                    Math.max(noDelete, oneDelete));
        }

        System.out.println("Maximum Subarray Sum: " + maxSum);

        sc.close();
    }
}

