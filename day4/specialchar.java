package day4;

public class specialchar {
      public static void main(String[] args) {
        String str = "ab12cd23";
        StringBuilder digitsOnly = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!(Character.isLetterOrDigit(ch))) {
                digitsOnly.append(ch);
            }
        }

        System.out.println("Digits in the string: " + digitsOnly.toString());
    }
}


