public class FindFirstNegNuminEveryWindowofSizeK{
    public static void main(String[] args) {
        int Array[] = {12,-1,-7,8,-15,30,16,28};
        int k = 3;
        int firstNegative = 0;

        for(int i = 0; i < Array.length-k+1; i++){
            firstNegative = 0;
            for(int j = i; j < i+k; j++){
                if(Array[j] < 0){
                    firstNegative = Array[j];                    
                    break;
                }
            }
          System.out.print(firstNegative + " ");
        }
    }
}