package day13;
 import java.util.*;
public class listoperation {
   

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        List<String> list = new ArrayList<>();

        while (true) {

            System.out.println("\n1.Add");
            System.out.println("2.Display");
            System.out.println("3.Get");
            System.out.println("4.Update");
            System.out.println("5.Remove");
            System.out.println("6.Size");
            System.out.println("7.Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Name: ");
                    list.add(sc.nextLine());
                    break;

                case 2:
                    for (int i = 0; i < list.size(); i++) {
                        System.out.println(i + " : " + list.get(i));
                    }
                    break;

                case 3:
                    System.out.print("Enter Index: ");
                    int index = sc.nextInt();
                    System.out.println(list.get(index));
                    break;

                case 4:
                    System.out.print("Enter Index: ");
                    index = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    list.set(index, sc.nextLine());
                    break;

                case 5:
                    System.out.print("Enter Index: ");
                    index = sc.nextInt();
                    list.remove(index);
                    break;

                case 6:
                    System.out.println("Size = " + list.size());
                    break;

                case 7:
                    System.out.println("Program End");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
}
