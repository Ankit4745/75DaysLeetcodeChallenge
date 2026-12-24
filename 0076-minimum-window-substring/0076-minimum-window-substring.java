class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() == 0 || t.length() == 0 ||
                s.length() < t.length()) {
            return new String();
        }
        int[] Hmap = new int[128];
        int count = t.length();
        int st = 0, e = 0, ml = Integer.MAX_VALUE, si = 0;
        
        for (char c : t.toCharArray()) {
            Hmap[c]++;
        }

        char[] ch = s.toCharArray();

        while (e < ch.length) {
            if (Hmap[ch[e++]]-- > 0) {
                count--;
            }
            while (count == 0) {
                if (e - st < ml) {
                    si = st;
                    ml = e - st;
                }
                if (Hmap[ch[st++]]++ == 0) {
                    count++;
                }
            }
        }

        return ml == Integer.MAX_VALUE ? new String() :
                new String(ch, si, ml);
    }
}