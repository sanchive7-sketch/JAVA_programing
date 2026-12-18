package day17;

public class splitthestring {
    public static void main(String[] args) {
        String s = "hello, hey, omg, bye";
        String[] arr = s.split(",");
        for(String str:arr){
            String result = str.substring(0,1).toUpperCase() + str.substring(1);
            System.out.println(result);
        }
    }
}
