public class FindsubArraywithGivenSum{
    public static void main(String[] args) {
        int Array[] = {1, 2, 3, 7, 5};
        int k = 12;
        int start = 0;
        int currentSum = 0;

        for(int i = 0; i < Array.length; i++){
            currentSum = currentSum + Array[i];
            while(currentSum > k){
                currentSum = currentSum - Array[start];
                start++;
            }
            if(currentSum == k){
                System.out.println(start + " " + i);
            }
        }
    }
}