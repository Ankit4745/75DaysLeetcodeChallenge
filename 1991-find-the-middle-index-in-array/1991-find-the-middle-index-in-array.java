class Solution {
    public int findMiddleIndex(int[] nums) {
       
        int n = nums.length;
        int[] prefix = new int[n];
        int[] srefix = new int[n];
        prefix[0] = nums[0];
        srefix[n-1] = nums[n-1];
        for(int i=1;i<n;i++){
            prefix[i] = nums[i]+prefix[i-1];
        }
         for(int i=n-2;i>=0;i--){
            srefix[i] = nums[i]+srefix[i+1];
        }
        
        for(int i=0;i<n;i++ ){
            if(prefix[i] == srefix[i]) return i;
        }


        return -1;
    }
}