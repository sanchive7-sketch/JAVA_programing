package day17;
import java.util.Scanner;
public class sumofnumbers {
        public static void main(String[] args) {
            int sum = 0;
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            sum = n*(n+1)/2;
            System.out.println(sum);

        }
}
