public class UnionOfTwoArrays{
    public static void main(String[] args) {
        int Array1[] = {1, 2, 3};
        int Array2[] = {2, 3, 4};
        int k = 0;
        int Array3[] = new int[Array1.length + Array2.length];
        int m = Array1.length;
        boolean isDuplicate = false;

        for(int i = 0; i < Array1.length; i++){
            Array3[k] = Array1[i];
            k++;          
        }
        
        for(int j = 0; j < Array2.length; j++){
            isDuplicate = false;
            for(k = 0; k < m; k++){
                if(Array3[k] == Array2[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(isDuplicate == false){
                    Array3[m] = Array2[j];
                    m++;
                }
        }

        for(int t = 0; t < m; t++){
               System.out.print(Array3[t] + " ");
        }       
    }
}