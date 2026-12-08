class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        long[] prefixarray = new long[nums.length];
        long maxsum=0;
        for(int i=0;i<nums.length;i++)
        {
           maxsum +=nums[i];
             prefixarray[i]=maxsum;

        }
        maxsum=prefixarray[nums.length-1];

        int minindex=0;
        int minvalue=Integer.MAX_VALUE;

        for(int i=0;i<prefixarray.length;i++)
        {
            long first = (prefixarray[i]/(i+1));
            long second=0;
            if(nums.length-i-1 >0)
            second= (maxsum-prefixarray[i])/(nums.length-i-1);
           int calvalue =(int) Math.abs(first-second);
           if(calvalue<minvalue)
           {
            
             minvalue=calvalue;
             minindex=i;
             System.out.println(minindex+": "+minvalue);
           }
        }
        return minindex;

    }
}