class Solution {
    public int missingNumber(int[] nums) {
        
        int sum_array = 0;
        for(int n : nums)
        {
            sum_array+=n; // sum_aray=prev+n
        }
       int actual= (nums.length*(nums.length+1))/2;
       return actual-sum_array;
    }
}