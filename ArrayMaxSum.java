package dsaone;

public class ArrayMaxSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 30, 10, 11};
        //Brute Force Solution
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum = sum + arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        System.out.println("Max sum :: " + maxSum);
        // optimise solution
        
    }
}
