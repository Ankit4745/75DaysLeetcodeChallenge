class Solution {

    public int digitSum( int n){
         int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        return sum;
    }
    public long countPairs(int[] nums, int d) {
        

        int[] feq = new int[91];
        long ans =0;

         for (int j = d; j < nums.length; j++) {
        int sum1 = digitSum(nums[j - d]);
         feq[sum1]++;

      int sum2 = digitSum(nums[j]);
            ans += feq[sum2];
         }
         return ans;
    }
}