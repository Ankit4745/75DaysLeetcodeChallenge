class Solution {
    public int numSubarraysWithSum(int[] nums, int k) {
      

        int n= nums.length;
        int[] arr = new int[n+1];
        arr[0] =1;
        int count =0;
        int ans=0;

        for(int i=0;i<n;i++){
            if(nums[i] %2 == 1)
{
    count++;
}  int dif = count -k;

if(dif>=0) ans += arr[dif];
arr[count]++;
      }
      return ans;

    }
}
    