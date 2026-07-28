package day13;


import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    String rollNumber;
    long phoneNumber;

    Student(String name, String rollNumber, long phoneNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.phoneNumber = phoneNumber;
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Phone Number : " + phoneNumber);
        
    }
}

public class list {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\nSTUDENT MANAGEMENT ");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    String roll = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    long phone = sc.nextLong();
                    sc.nextLine();

                    students.add(new Student(name, roll, phone));
                    System.out.println("Student Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Roll Number to Update: ");
                    String updateRoll = sc.nextLine();

                    boolean updated = false;

                    for (Student s : students) {
                        if (s.rollNumber.equals(updateRoll)) {

                            System.out.print("Enter New Name: ");
                            s.name = sc.nextLine();

                            System.out.print("Enter New Phone Number: ");
                            s.phoneNumber = sc.nextLong();
                            sc.nextLine();

                            System.out.println("Student Updated Successfully.");
                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Remove: ");
                    String removeRoll = sc.nextLine();

                    boolean removed = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).rollNumber.equals(removeRoll)) {
                            students.remove(i);
                            System.out.println("Student Removed Successfully.");
                            removed = true;
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Students Available.");
                    } else {
                        System.out.println("\nStudent Details:");
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Program Exited.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Nothing here.");
            }
        }
    }
}
