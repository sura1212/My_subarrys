import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int n=arr.length;
        int curr = arr[0];
        int max = arr[0];

        int start = 0;
        int end = 0;
        int temp = 0;

        for(int i = 1; i < n; i++) {

            if(arr[i] > curr + arr[i]) {
                curr = arr[i];
                temp = i;
            } else {
                curr += arr[i];
            }

            if(curr > max) {
                max = curr;
                start = temp;
                end = i;
            }
        }

        System.out.println("Maximum sum = " + max);
        System.out.println("Starting index = " + start);
        System.out.println("Ending index = " + end);
    }
    
}
