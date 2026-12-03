public class CountInversionInArray{
    public static void main(String[] args) {
        int Array[] = {2, 4, 1, 3, 5, 2};
        int count = 0;

        for(int i = 0; i < Array.length; i++){
            for(int j = i+1; j < Array.length; j++){
                if(Array[i] > Array[j]){
                    count++;
                }
            }
        }
        System.out.println("Total Inversions : " + count);
    }
}