public class CountsubArraywithsumK{
    public static void main(String args[]){
        int Array[] = {1, 1, 1};
        int k = 2;
        int currentSum = 0;
        int count = 0;

        for(int i = 0; i < Array.length; i++){
            currentSum = 0;
            for(int j = i; j < Array.length; j++){
                currentSum = currentSum + Array[j];
                if(currentSum == k){
                count++;
                }
            }             
        }
        System.out.println("Count is : " + count);
    }
}