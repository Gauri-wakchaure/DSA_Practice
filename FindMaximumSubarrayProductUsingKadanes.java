public class FindMaximumSubarrayProductUsingKadanes{
    public static void main(String args[]){
        int Array[] = {2,3,-2,4};
        int currentMax = Array[0];
        int currentMin = Array[0];
        int maxProduct = Array[0];

        for(int i = 1; i < Array.length; i++){
            int oldMax = currentMax;
            int oldMin = currentMin;
            int product1 = Array[i];
            int product2 = oldMax * Array[i];
            int product3 = oldMin * Array[i];

            currentMax = product1;

            if(product2 > currentMax){
                currentMax = product2;
            }
            if(product3 > currentMax){
                 currentMax = product3;
            }

            currentMin = product1;

            if(product2 < currentMin){
                currentMin = product2;
            }
            if(product3 < currentMin){
                currentMin = product3;
            } 
            if(currentMax > maxProduct){
                  maxProduct = currentMax;
            }
        }      
        System.out.print(maxProduct);
    }
}