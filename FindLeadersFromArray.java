public class FindLeadersFromArray{
    public static void main(String[] args) {
        int Array[] = {16,17,4,3,5,2,4};
        int max = Array[Array.length-1];

        for(int i = Array.length-1; i >= 0; i--){
            if(Array[i] >= max){
                max = Array[i];
                System.out.print(max + " ");
            }
        }
    }
}