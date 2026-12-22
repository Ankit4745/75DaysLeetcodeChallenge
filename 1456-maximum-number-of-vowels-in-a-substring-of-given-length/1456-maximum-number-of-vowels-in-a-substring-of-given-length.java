class Solution {


    private int vol(char c){
        if(c == 'a' || c == 'e' || c == 'o' || c == 'i'  || c == 'u'){
            return 1;
        }
        return 0;
    }
    public int maxVowels(String s, int k) {
        int count=0;
        int ans =0;
        int i=0;
        int j=0;
        for(;i<k;i++){
            count  += vol(s.charAt(i));
        }
    ans = count;
        while(i<s.length()){
            count -= vol(s.charAt(j++));
            count+= vol(s.charAt(i++));

            ans = Math.max(ans,count);
        }
        return ans;
    }


}