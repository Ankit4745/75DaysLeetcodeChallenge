class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] arr = new int[2];
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++){
            if(nums[i] == nums[i+1]){
                arr[0] = nums[i];
            }
        }
         for(int i=0;i<nums.length-1;i++){
          if(nums[i+1] - nums[i] > 1){
                arr[1] = nums[i]+1;
                break;
            }
        }

        if(arr[1] == 0){
            if(nums[0] != 1){
                arr[1] = 1;
            } else {
                arr[1] = nums.length;
            }
        }

        return arr;
    }
}