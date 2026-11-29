public class rotateArrayLeftByK{
    public static void main(String[] args) {
        int Array[] = {1, 2, 3, 4, 5};
        int k = 2;
         
        for(int i = 0; i < k; i++){
             int temp = Array[0];
             for(int j = 0; j < Array.length-1; j++){
                   Array[j] = Array[j+1];
                }
                Array[Array.length-1] = temp;
            }

            for(int j = 0; j < Array.length; j++){
               System.out.print(Array[j] + " ");
            }
        }       
    }