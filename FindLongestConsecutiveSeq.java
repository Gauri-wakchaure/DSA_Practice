public class FindLongestConsecutiveSeq{
    public static void main(String[] args) {
        int Array[] = {100, 4, 200, 1, 3, 2};
        int temp = 0;
        int count = 1;
        int maxCount = 1;

        for(int i = 0; i < Array.length; i++){
            for(int j = 0; j < Array.length; j++){
                if(Array[i] < Array[j] && i != j){
                   temp = Array[j];
                   Array[j] = Array[i];
                   Array[i] = temp;
                }
            }
        }

        for(int r = 1; r < Array.length; r++){
            if(Array[r] == Array[r-1] +1){
               count++;
            }else{
                count = 1;
            }
            maxCount = Math.max(count, maxCount);
        }

        for(int j = 0; j < Array.length; j++){
           System.out.print(Array[j] + " ");
        }
        System.out.print("Longest Consecutive Sequence is : " + maxCount);
    }
}