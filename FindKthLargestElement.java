public class FindKthLargestElement{
    public static void main(String[] args) {
      int Array[] = {3, 10, 2, 1, 8, 5, 9, 6, 4, 7};
      int temp = 0;
      int k = 5;
      int Index = Array.length-k;

      for(int i = 0; i < Array.length-1; i++){
        for(int j = 0; j < Array.length-1; j++){
            if(Array[j] > Array[j+1]){
               temp = Array[j+1];
               Array[j+1] = Array[j];
               Array[j] = temp;
            }
        }
      }
      System.out.println("Kth Largest Element : " + Array[Index]);     
    }
}