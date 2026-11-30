public class FindProductOfArrayExceptSelf{
    public static void main(String args[]){
        int Array[] = {1, 2, 3, 4};

        for(int i = 0; i < Array.length; i++){
            int product = 1;
            for(int j = 0; j < Array.length; j++){
                if(i != j){
                    product = product * Array[j];
                }
            }
            System.out.print(product + " ");
        }
    }
}