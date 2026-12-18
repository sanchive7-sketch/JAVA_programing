package day17;

public class sample3 {
    public static void main(String[] args) {
       String str = "mrunaal";
        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {

                result = result + ch + ch + ch;
            }
            else {
                result = result + ch;
            }
        }

        System.out.println(result);
    }
}
