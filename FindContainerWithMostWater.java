public class FindContainerWithMostWater{
    public static void main(String[] args) {
        int Array[] = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int left = 0;
        int right = Array.length-1;
        int maxWater = 0;
        int width = 0;
        int minHeight = 0;
        int water = 0;

        while(left < right){
            width = right - left;
            minHeight = Math.min(Array[right], Array[left]);
            water = minHeight * width;

            if(water > maxWater){
                maxWater = water;
            }

            if(Array[left] < Array[right]){
                left++;
            }else{
                right--;
            }
        }
        System.out.println("MaxWater is : " + maxWater);
    }
}