public class FindEquilibriumIndex{
    public static void main(String[] args) {
        int Array[] = {-7,1,5,2,-4,3,0};
        int totalSum = 0;
        int leftSum = 0;
        int equilibriumIndex = -1;
        
         for(int i = 0; i < Array.length; i++){
              totalSum = totalSum + Array[i];
         } 
        
        for(int j = 0; j < Array.length; j++){
            int rightSum = totalSum - leftSum - Array[j];
            if(rightSum == leftSum){
                equilibriumIndex = j;
                break;
            }
              leftSum = leftSum + Array[j];           
        }
        System.out.println(equilibriumIndex);
    }
}