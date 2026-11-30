public class FindMaximumSubarraySumUsingKadanes{
    public static void main(String[] args) {
        int Array[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int currentSum = Array[0];
        int maxSum = Array[0];

        for(int i = 1; i < Array.length; i++){
                currentSum = currentSum + Array[i];
            if(currentSum < Array[i]){
                currentSum = Array[i];
            } 
            if(currentSum > maxSum){
                maxSum = currentSum;
            }     
        }
        System.out.println("Max SubArray Sum is : " + maxSum);
    }
}