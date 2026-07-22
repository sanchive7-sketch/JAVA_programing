package day8;
import java.util.Scanner;
public class arraycolumnmultiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[][]= new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int prd=1;
            for(int j=0;j<n;j++){
                prd*=arr[j][i];
            }
        }
    }
}
