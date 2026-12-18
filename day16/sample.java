package day16;

public class sample {
    public static void main(String[] args){
        int sum =0;
        String s = "hello, hey, omg, bye";
        for(int i=0; i<s.length(); i++){
            sum += s.charAt(i);
        }
        System.out.println(sum);
    }
}
