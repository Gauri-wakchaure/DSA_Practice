public class MergeTwoSortedArrays{
    public static void main(String[] args) {
        int Array1[] = {1, 3, 5};
        int Array2[] = {2, 4, 6};
        int k = 0;
        int Array3[] = new int[Array1.length + Array2.length];

        for(int i = 0; i < Array1.length-1; i++){
            Array3[k] = Array1[i];
            k++;

        for(int j = 0; j < Array2.length; j++){
            if(Array2[j] > Array1[i] && Array2[j] < Array1[i+1]){
              Array3[k] = Array2[j];
              k++;
            }
        }
        }
        Array3[k] = Array1[Array1.length-1];
        k++;
        Array3[k] = Array2[Array2.length-1];
        k++;

        for(int t = 0; t < Array3.length; t++){
           System.out.print(Array3[t] + " ");
        }
        
    }
}