class Solution {
    public int majorityElement(int[] nums) {

       int count=0;
       int majorityelement=0;
       for(int num : nums)
       {
         if(count==0) majorityelement=num;
         if(majorityelement==num) count++;
         else count--;
       }
    return majorityelement;

    }
}