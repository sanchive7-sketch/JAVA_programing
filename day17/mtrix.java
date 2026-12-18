package day17;
import java.util.Scanner;
public class mtrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                a[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            if(i%2==0){
                for(int j=0;j<3;j++){
                    System.out.print(a[i][j]+" ");
                }
            }
            else{
                for(int j=2;j>=0;j--){
                    System.out.print(a[i][j]+" ");
                }
            }
            System.out.println();
        }
    }   
}
