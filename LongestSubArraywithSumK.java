public class LongestSubArraywithSumK{
    public static void main(String[] args) {
        int Array[] = {10, 5, 2, 7, 1, 9};
        int k = 15;
        int currentSum = 0;
        int maxLength = 0;
        

        for(int i = 0; i < Array.length; i++){
            currentSum = 0;
            for(int j = i; j < Array.length; j++){
                int length = j-i+1;
                currentSum = currentSum + Array[j];
                if(currentSum == k){
                   if(length > maxLength){
                    maxLength = length;
                   }
                }       
            }
        }
        System.out.println("MaxLength is : " + maxLength);
    }
}