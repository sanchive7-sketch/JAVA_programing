package day17;

public class sample1 {
    public static void main(String[] args) {
        int x = 5;
        if(++x == x++){
            x++;
            System.out.println(++x);
        }
        else{
        ++x;
        x++;
        System.out.println(x++);
    }
    }
}
