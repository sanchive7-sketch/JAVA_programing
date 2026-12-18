package daay21;

public class sumofsubarray {
    static int sum(int[] arr,int a,int b){
        if(a==b){
            return arr[a];
        }
        return arr[a]+sum(arr,a+1,b);
    }

    public static void main(String[] args) {
        int nums[] = {1,2,3,4,5,6,7,8};
        System.err.println(sum(nums,2,5));
    }
}

