public class SortArrayOfZerosOnes{
    public static void main(String[] args) {
        int Array[] = {1,0,1,0,1,0};
        int count = 0;


        for(int i = 0; i < Array.length; i++){
            if(Array[i] == 0){
                count++;
            }
        }

            for(int j = 0; j < count; j++){
                Array[j] = 0;
            }

            for(int k = count; k < Array.length; k++){
                Array[k] = 1;
            }
        

        for(int j = 0; j < Array.length; j++){
            System.out.print(Array[j] + " ");
        }
    }
}   