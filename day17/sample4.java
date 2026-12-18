package day17;
import java.util.Arrays;
import java.util.Scanner;
public class sample4 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int arr[] = new int[sc.nextInt()];
       for(int i=0; i<arr.length; i++){
           arr[i] = sc.nextInt();
       }
       int mid = arr.length/2;
       Arrays.sort(arr,0,mid+1);
       for(int i=mid+1; i<arr.length; i++){
          arr[i] = arr[i]*10;
       }
       for(int i=0; i<arr.length; i++){
           System.out.print(arr[i] + " ");
       }
    }
}
    
