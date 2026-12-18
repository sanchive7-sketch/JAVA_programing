package day17;

public class charmatrixdiagonalconcat {
    public static void main(String[] args) {
        char[][] arr = {{'a','b','c'},{'d','e','f'},{'g','h','i'}};
        StringBuilder result = new StringBuilder();
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(i==j||i+j==arr.length-1){
                    result.append(arr[i][j]);
                }
            }
        }
        System.out.println(result);
    }
}
