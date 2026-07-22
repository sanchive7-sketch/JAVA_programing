package day8;

public class findmissingelement {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,8};
        int n=arr[arr.length-1];
        int total=(n*(n+1))/2;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        int missing = total-sum;
        System.out.println("missing element"+ " "+missing);
    }
}
