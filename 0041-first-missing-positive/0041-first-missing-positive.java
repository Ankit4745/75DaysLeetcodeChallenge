class Solution {
    public int firstMissingPositive(int[] nums) {

        int i=0;
        while(i<nums.length){

            int ci = nums[i]-1;
            if(nums[i]>0 && nums[i]<=nums.length && nums[i] != nums[ci]){
                int temp = nums[i];
                nums[i] = nums[ci];
                nums[ci] = temp;
                
                            }else{
                                i++;
                            }

        }

        for(int k=0;k<nums.length;k++){
            if(nums[k] != k+1){
                return k+1;
            }
        }

        return nums.length+1;
    }
}