public class TrappingRainWaterProblem{
    public static void main(String args[]){
        int Array[] = {4, 2, 0, 3, 2, 5};
        int totalWater = 0;

        for(int i = 0; i < Array.length; i++){
            int water;
            int leftMaxHeight = 0;
            int rightMaxHeight = 0;
            for(int j = 0; j <= i; j++){
                if(leftMaxHeight < Array[j]){
                    leftMaxHeight = Array[j];
                }
            }

            for(int j = i; j < Array.length; j++){
               if(rightMaxHeight < Array[j]){
                    rightMaxHeight = Array[j];
                }
            }
            
            water = Math.min(leftMaxHeight, rightMaxHeight) - Array[i];
            totalWater = totalWater + water;
        }
        System.out.println(totalWater);
    }
}