public class IntersectionOfTwoArrays{
    public static void main(String[] args) {
        int Array1[] = {1,2,2,3};
        int Array2[] = {2,2,4};

        for(int i = 0; i < Array1.length; i++){
            for(int j = 0; j < Array2.length; j++){
                if(Array1[i] == Array2[j] && Array2[j] != -1){
                    System.out.print(Array1[i] + " ");
                    Array2[j] = -1;
                    break;
                }
            }
        }
    }
}