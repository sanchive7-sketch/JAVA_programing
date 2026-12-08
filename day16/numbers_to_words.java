package day16;

public class numbers_to_words {
    public static void main(String[] args) {
        int number = 123;
        String words = convertNumberToWords(number);
        System.out.println("The number " + number + " in words is: " + words);
    }

    public static String convertNumberToWords(int number) {
        String[] ones = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
        String[] teens = {"ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        String[] tens = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};

        if (number == 0) {
            return "zero";
        }

        String result = "";
        if (number >= 1000) {
            result += convertNumberToWords(number / 1000) + " thousand ";
            number %= 1000;
        }
        if (number >= 100) {
            result += ones[number / 100] + " hundred ";
            number %= 100;
        }
        if (number >= 20) {
            result += tens[number / 10] + " ";
            number %= 10;
        }
        if (number >= 10) {
            result += teens[number - 10] + " ";
        } else if (number > 0) {
            result += ones[number] + " ";
        }
        return result.trim();
    }
}

}
