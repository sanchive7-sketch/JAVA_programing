
package day2;
import java.util.Scanner;
public class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char G = sc.next().charAt(0);
        G=Character.toUpperCase(G);
        switch (G) {
            case 'A':

            case 'B':

            case 'C':
                System.out.println("Pass");
                break;

            case 'D':
                System.out.println("Fail");
                break;

            case 'E':
                System.out.println("Fail");
                break;

    }
    
}
}