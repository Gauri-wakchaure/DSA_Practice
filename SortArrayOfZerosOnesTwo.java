public class SortArrayOfZerosOnesTwo{
    public static void main(String[] args) {
        int Array[] = {2, 0, 2, 1, 1, 0, 2, 1, 0};
        int count = 0;
        int count1 = 0;
        int count2 = 0;

        for(int i = 0; i < Array.length; i++){
            if(Array[i] == 0){
                count++;
            }else if(Array[i] == 1){
                count1++;
            }else{
                count2++;
            }
        }

        for(int j = 0; j < count; j++){
            Array[j] = 0;
        }

        for(int k = count; k < count + count1; k++){
            Array[k] = 1;
        }

        for(int t = count + count1; t < Array.length; t++){
            Array[t] = 2;
        }

        for(int r = 0; r < Array.length; r++){
            System.out.print(Array[r] + " ");
        }
    }
}