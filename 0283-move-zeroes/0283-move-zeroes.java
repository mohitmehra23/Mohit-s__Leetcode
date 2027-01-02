class Solution {
    public void moveZeroes(int[] nums) {

        // j = position where the next non-zero element should be placed
        int j = 0 ;  

            // i scans the entire array to find non-zero elements
        for(int i = 0 ; i < nums.length ; i++){  

            // If a non-zero element is found
            if( nums[i] != 0)      
            {
            // Move the non-zero element to index j by swapping
             int temp = nums[i];
             nums[i] = nums[j];
             nums[j] = temp;   
         
            // Current position is filled,
            // so move j to the next position
             j++;
            }
        }
    }
}