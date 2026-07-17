package day3;

public class target {
    public static void main(String[] args) {
    int target=12;
    int[] numbers = {4,7,8,7,2,3};

    for(int i=0; i<numbers.length; i++) {
        for(int j=i+1; j<numbers.length; j++) {
            if(numbers[i]+numbers[j]==target) {
                System.out.println("Pair found: (" + numbers[i] + ", " + numbers[j] + ")");
            }
        }
    }
}
}
