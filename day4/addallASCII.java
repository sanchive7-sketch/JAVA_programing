package day4;

public class addallASCII {
    public static void main(String[] args) {
        String str = "abcdefg";
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            sum += str.charAt(i);
        }
        System.out.println("Sum of all ASCII values: " + sum);
    }
}