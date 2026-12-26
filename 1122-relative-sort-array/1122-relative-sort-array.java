class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int max =0;
        int n = arr1.length;
        int m = arr2.length;
        for(int i=0;i<n;i++){
            max = Math.max(max,arr1[i]);
        }
        int[] count = new int[max+1];

        for(int i=0;i<n;i++){
            int temp = arr1[i];
            count[temp]++;
        }
        int j=0;
        int[] ans = new int[n];
        for(int i=0;i<m;i++){
            int temp = arr2[i];
            while(count[temp]>0){
                ans[j] = temp;
                j++;
                count[temp]--;
            }
        }
        for(int i=0; i<max+1;i++){
            while(count[i]>0){
                ans[j] = i;
                j++;
                count[i]--;
            }
        }


        return ans;
    }
}