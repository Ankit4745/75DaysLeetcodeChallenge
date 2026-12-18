class Solution {
    public int maxAbsoluteSum(int[] nums) {

        int min= 0;
        int max =0;
        int sum =0;
        int csum=0;
        for(int i=0;i<nums.length;i++){
            
            sum += nums[i];
            csum += nums[i];

            max = Math.max(max, sum);
            min = Math.min(min, csum);

            if (sum < 0) sum = 0;
            if (csum > 0) csum = 0;

        }
        return Math.max(max, Math.abs(min));

    }
       
}