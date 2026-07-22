package day8;

import java.util.Scanner;

public class HotelMenu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== HOTEL MENU =====");
            System.out.println("1. Idli      - Rs.40");
            System.out.println("2. Dosa      - Rs.60");
            System.out.println("3. Biryani   - Rs.150");
            System.out.println("4. Fried Rice- Rs.120");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("You selected Idli");
                    System.out.println("Amount to pay: Rs.40");
                    break;

                case 2:
                    System.out.println("You selected Dosa");
                    System.out.println("Amount to pay: Rs.60");
                    break;

                case 3:
                    System.out.println("You selected Biryani");
                    System.out.println("Amount to pay: Rs.150");
                    break;

                case 4:
                    System.out.println("You selected Fried Rice");
                    System.out.println("Amount to pay: Rs.120");
                    break;

                case 5:
                    System.out.println("Thank you! Visit Again.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter numbers only.");
        }

        sc.close();
    }
}