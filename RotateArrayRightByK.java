public class RotateArrayRightByK{
    public static void main(String[] args) {
        int Array[] = {1, 2, 3, 4, 5, 6, 7};
        int k = 2;

        for(int i = 0; i < k; i++){
            int temp = Array[Array.length-1];
            for(int j = Array.length-1; j > 0; j--){
               Array[j] = Array[j-1];
            }
             Array[0] = temp;
        }

        for(int j = 0; j < Array.length; j++){
            System.out.print(Array[j] + " ");
        }
    }
}