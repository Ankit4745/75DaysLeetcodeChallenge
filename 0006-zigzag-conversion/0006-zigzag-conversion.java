class Solution {
    public String convert(String s, int n) {
         
        String[] ans = new String[n];
        for(int i=0;i<n;i++){
            ans[i] = "";
        }

        int i=0;
        while(i<s.length()){

            for(int j=0;j<n && i<s.length();j++){
                ans[j] += s.charAt(i++);

            }
            for(int j = n-2;j>0  && i<s.length();j--){
                ans[j] += s.charAt(i++);
            }
           
           
        }
         String count = "";
            for(String str: ans){
                count += str;
            }
         return count;

    }
}