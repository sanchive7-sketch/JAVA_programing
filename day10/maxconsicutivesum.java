package day10;

public class maxconsicutivesum {
    public static void main(String[] args) {
        int arr[]={5,6,-2,1,2,3,-3};
        int maxSoFar = 0;
        
        
        for (int i = 0; i < arr.length; i++) {
            int current =0;
           for(int j=i;j<i+4 && j<arr.length;j++){
               current += arr[j];
               
           }
           maxSoFar = Math.max(maxSoFar, current);
          
        }
        
        System.out.println(maxSoFar);
    }

}