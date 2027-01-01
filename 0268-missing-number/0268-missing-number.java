class Solution {
    public int missingNumber(int[] nums) {
        // array sum
         int sum = 0;
         for(int num : nums) sum+=num;
         // actual sum 
         // n(n+1)/2;
         int actual = (nums.length*(nums.length+1))/2;
  return actual-sum;
    }
}