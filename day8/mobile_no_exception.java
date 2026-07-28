package day8;
import  java.util.Scanner;
public class mobile_no_exception {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mobile number: ");
        String mobileNumber = sc.nextLine();

        try {
            validateMobileNumber(mobileNumber);
            System.out.println("Valid mobile number: " + mobileNumber);
        } catch (InvalidMobileNumberException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void validateMobileNumber(String mobileNumber)
            throws InvalidMobileNumberException {

        if (mobileNumber.length() != 10 || !mobileNumber.matches("\\d+")) {
            throw new InvalidMobileNumberException(
                    "Invalid mobile number. It must be 10 digits long and contain only numbers.");
        }
    }

    public static class InvalidMobileNumberException extends Exception {

        public InvalidMobileNumberException(String message) {
            super(message);
        }
    }
}
