import java.util.Scanner;

public class Task11 {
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
        int min=arr[0];
        int currnt=arr[0];
        for(int i=1; i<n; i++){
            currnt=Math.min(arr[i],arr[i]+currnt);
            min=Math.min(currnt,min);
        }
        System.out.println(min);
    }
    
}
