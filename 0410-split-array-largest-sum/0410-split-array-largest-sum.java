class Solution {
    public int splitArray(int[] nums, int k) {
        
        int s =0;
        int e =0;
        int ans =0;
        for(int i=0;i<nums.length;i++){
            s = Math.max(s,nums[i]);
            e += nums[i];
        }

        while(s<=e){
            int m = (s+e)/2;
            if(check(m,nums,k)){
                ans = m;
                e = m-1;
            }else{
                s = m+1;
                            }
        }
        return ans;
    }
    public boolean check(int mid, int[] nums, int k){
        int sum =0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]> mid){
                return false;
            }
            sum+= nums[i];
            if(sum>mid){
                count++;
                sum = nums[i];
            }
        }
        count++;
        if(count<=k) return true;
        return false;

    }
}