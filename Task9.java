import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        
    Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        System.out.println("enter the array elements");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
         int count = 0;
        int max = 0;
        int start = 0;
        int end = -1;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] > 0) {
                count++;

                if(count <max) {
                    max = count;
                    end = i;
                    start = i - count + 1;
                }
            } 
            else {
                count = 0;
            }
        }

        System.out.println("Longest length = " + max);
        System.out.println("Starting index = " + start);
        System.out.println("Ending index = " + end);
    }
    
}

    

