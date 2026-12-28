class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int s =0;
        int e = (int) 1e9;
        int ans =-1;

        while(s<=e){
            int mid = s+ (e-s)/2;
            int c =0;
            int a =0;

            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i] <= mid){
                    c++;
                    if(c>=k){
                        a++;
                        c=0;
                    }
                }else{
                    c=0;
                }
            }
            if(a>=m){
                ans = mid;
                e = mid-1;
            }else{
                s = mid +1;
            }
        }
        return ans;
    }
}