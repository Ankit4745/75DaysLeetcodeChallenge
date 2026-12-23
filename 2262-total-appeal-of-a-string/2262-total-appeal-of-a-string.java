class Solution {
    public long appealSum(String s) {
        

        int[] arr = new int[26];
        Arrays.fill(arr,-1);

        long cur =0;
        long count =0;

        for(int i=0;i<s.length();i++){

            int temp = s.charAt(i) -'a';
            cur += i - arr[temp];
            count += cur;
            arr[temp] = i;
        }
        return count;
    }
}