class Solution {
    public int[] buildArray(int[] nums) {
        int[] arr = new int[nums.length];
        int i = 0;                                      
        for(int value : nums){           // time complexity - O(n)        
        arr[i] = nums[value];            //space complexity - O(n)
            i++;
        }
        return arr;
    }
}
