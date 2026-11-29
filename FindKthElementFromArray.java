public class FindKthElementFromArray{
    // Find Kth Largest Element from array 
    // K = 2 means find second largest element
    public static void main(String[] args) {
        int Array[] = {3, 10, 2, 1, 8, 5, 6, 4, 7};
        int largest = Integer.MIN_VALUE;
        int second_Largest = Integer.MIN_VALUE;
        int k = 2;

        for(int i = 0; i < Array.length; i++){  
                if(largest < Array[i]){
                    second_Largest = largest;
                    largest = Array[i];
                }
                else if(Array[i] > second_Largest && Array[i] < largest){
                 second_Largest = Array[i];
                }
            }
        System.out.println("Second Largest : " + second_Largest);       
        }
    }