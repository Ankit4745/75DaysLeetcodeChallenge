class Solution {
    fun kthGrammar(n: Int, k: Int): Int {
        if(n==1) return 0;
        val l = 1 shl (n-2);
        if(k <= l) return kthGrammar(n-1, k);
        else return 1-kthGrammar(n-1, k-l);
    }
}