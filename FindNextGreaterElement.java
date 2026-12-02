public class FindNextGreaterElement{
    public static void main(String[] args) {
        int Array[] = {4, 5, 2, 25, 82};
        int Answer = 0;
        boolean found = false;

        for(int i = 0; i < Array.length; i++){
            found = false;
             for(int j = i+1; j < Array.length; j++){
                if(Array[j] > Array[i]){
                    Answer = Array[j];
                    found = true;
                    break;
                } 
            }  
            if(found){
                System.out.print(Answer + " ");
            }else{
                 System.out.println(-1 + " ");
            }
        }
    }
}