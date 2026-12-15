import java.util.Scanner;

public class Task12 {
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
        int currnt=arr[0];
        for(int i=1;i<n;i++){
            currnt=Math.max(arr[i], currnt+arr[i]);
            max=Math.max(max,currnt);
        }
        System.out.println("max="+max);
    }
    
}
