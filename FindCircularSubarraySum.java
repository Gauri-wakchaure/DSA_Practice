public class FindCircularSubarraySum{
    public static void main(String[] args) {
        int Array[] = {5, -3, 5};
        int currentSum = 0;
        int maxSum= 0;
        int minSum = 0;
        int totalSum = 0;
        int circularSum = 0;

        for(int t = 0; t < Array.length; t++){
            totalSum = totalSum + Array[t];
        }
        
        currentSum = 0;       
        for(int i = 0; i < Array.length; i++){
            currentSum = Math.max(Array[i], currentSum + Array[i]);
            if(currentSum > maxSum){
                maxSum = currentSum;
            }
        }
        
        currentSum = 0;
        for(int j = 0; j < Array.length; j++){
            currentSum = Math.min(Array[j], currentSum + Array[j]);
            if(currentSum < minSum){
                minSum = currentSum;
            }
        }

        circularSum = totalSum - minSum;
        if(maxSum < 0){
            circularSum = maxSum;
        }else if(maxSum > circularSum){
            circularSum = maxSum;
        }
        System.out.println(circularSum);
    }
}