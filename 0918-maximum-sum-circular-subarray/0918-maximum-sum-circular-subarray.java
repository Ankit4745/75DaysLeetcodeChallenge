class Solution {

    private int k (int[] a){
        int sum = a[0];
        int ans = a[0];
        for(int i=1;i<a.length;i++){
                sum += a[i];
                if(sum<a[i]) sum = a[i];
                ans = Math.max(ans,sum);
        }
        return ans;
    }
    public int maxSubarraySumCircular(int[] nums) {
        

            if(nums.length == 0) return 0;
            int x = k(nums);
            int y=0;
            for(int i=0;i<nums.length;i++){
                y += nums[i];
                nums[i] *= -1;
            }
            int z = k(nums);
            if(y+z == 0) return x;
            return Math.max(x,y+z);
              }
       
}