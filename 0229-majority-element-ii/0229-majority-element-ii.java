class Solution {
    public List<Integer> majorityElement(int[] nums) {
        

        Map<Integer, Integer> count = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            count.put(nums[i], count.getOrDefault(nums[i], 0)+1);

        }

        List<Integer> ans = new ArrayList<>();
        int k = nums.length/3;

        for(Map.Entry<Integer, Integer> entry : count.entrySet()){
            int el = entry.getKey();
            int c = entry.getValue();
            if(c >k){
                ans.add(el);
            }
        }
        return ans;
    }
}