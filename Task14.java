import java.util.Scanner;

public class Task14 {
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
        int max=arr[0];
        int currn=arr[0];
        for(int i=1;i<n;i++){
            currn=Math.max(arr[i], currn+arr[i]);
            max=Math.max(max, currn);
        }
        System.out.println("max="+max);

     }
    
}
