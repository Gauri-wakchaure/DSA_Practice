public class FindFirstMaxElemetinEveryWindow{
    public static void main(String[] args) {
        int Array[] = {1,3,-1,-3,5,3,6,7};
        int k = 3;

        for(int i = 0; i < Array.length-k+1; i++){
            int firstMaxElement = 0;
            for(int j = i; j < i+k; j++){
               if(firstMaxElement < Array[j]){
                firstMaxElement = Array[j];
               }
            }
            System.out.print(firstMaxElement + " ");
        }
    }
}