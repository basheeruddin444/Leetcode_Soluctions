class Solution {
    public int missingNumber(int[] nums) {
        
         int sum =0;
         for(int num : nums) sum+=num;
         int actual = (nums.length*(nums.length+1)) /2; 
         return actual-sum;
    }
}