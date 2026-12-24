class Solution {
    public String shortestPalindrome(String s) {
        final String st = new StringBuilder(s).reverse().toString();

        for(int i=0;i<st.length();i++){
            if(s.startsWith(st.substring(i))){
                return st.substring(0, i)+s;
            }
        }
        return st+s;
    }
}