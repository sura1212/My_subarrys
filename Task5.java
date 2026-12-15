import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the windsize");
        int windsize=sc.nextInt();
        int curr=0;
        for(int i=0;i<windsize;i++){
            curr=curr+arr[i];

        }
        int max=0;
        for(int i=windsize;i<size;i++){
             curr = curr + arr[i] - arr[i-windsize];
            max = Math.max(max, curr);
        }
        System.out.println("max="+max);
    }

    
}
