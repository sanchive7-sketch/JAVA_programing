package day4;

public class digitsonly {
    
    public static void main(String[] args) {
        String str = "Mrunal Thakur 12345";
        StringBuilder digitsOnly = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isDigit(ch)) {
                digitsOnly.append(ch);
            }
        }

        System.out.println("Digits in the string: " + digitsOnly.toString());
    }
}
