package day16;

public class printnamefristlettercaps {
    public static void main(String[] args) {
        String name = "sanchive kumar";
        String[] words = name.split(" ");
        StringBuilder capitalizedWords = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                capitalizedWords.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }

        System.out.println(capitalizedWords.toString().trim());
    }
}
