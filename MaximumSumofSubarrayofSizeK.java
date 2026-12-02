public class MaximumSumofSubarrayofSizeK{
    public static void main(String[] args) {
        int Array[] = {2, 1, 5, 1, 3, 2, 3};
        int k = 3;
        int currentSum = 0;
        int maxSum = 0;

        for(int i = 0; i < k; i++){
            currentSum = currentSum + Array[i];
        }
        maxSum = currentSum;

        for(int j = k; j < Array.length; j++){
              currentSum = currentSum - Array[j-k];
              currentSum = currentSum + Array[j];

            if(currentSum > maxSum){
            maxSum = currentSum;
            }
        }
        System.out.println(maxSum);
    }
}