class Solution {
    public String frequencySort(String s) {
        int[] count = new int[128];
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)]++;
        }
        String str ="";
        for(int i=0;i<128;i++){
            int max =0;
            int ind=0;
            for(int j=0;j< 128;j++){
                if(count[j] >max){
                    max = count[j];
                    ind =j;
                }
            }

            for(int j=0;j<count[ind];j++){
                str += (char)(ind);
            }
            count[ind]=0;
            }
            return str;
        }
    }
