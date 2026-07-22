package day6;

public class peakelement {
    public static void main(String[] args) {
        int[] arr = {1, 3, 20, 4, 1, 0};
        int peak = findPeak(arr);
        System.out.println("Peak element is: " + peak);
    }

    public static int findPeak(int[] arr) {
        int n = arr.length;
        if (n == 0) return -1; // No elements
        if (n == 1) return arr[0]; // Only one element

        for (int i = 0; i < n; i++) {
            if ((i == 0 || arr[i] >= arr[i - 1]) && (i == n - 1 || arr[i] >= arr[i + 1])) {
                return arr[i];
            }
        }
        return -1; // No peak found
    }
}
