import java.util.Scanner;

public class Task13 {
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
        int maxSum=Integer.MAX_VALUE;
       for (int i = 0; i < size; i++) {
            int sum = 0;
            for (int j = i; j < size; j++) {
                sum += arr[j];
                if (sum > maxSum) {
                    maxSum = sum;
                    for(int k=i;k<=j;k++){
                        System.out.println(arr[k] + "");
                    }
                }
            }
       }
    }
}
