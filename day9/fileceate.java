package day9;
import java.io.*;
public class fileceate {
    public static void main(String[] args) {
        try {
            File f = new File("sanchive.txt");
            if (f.createNewFile()) {
                System.out.println("File created: " + f.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
