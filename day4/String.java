package day4;

public class String {
    public static void main(String[] args) {
        String Str = "10+5";
        String[] parts = Str.split("\\+");
        int result = Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
        System.out.println(result);

        
    }

}
