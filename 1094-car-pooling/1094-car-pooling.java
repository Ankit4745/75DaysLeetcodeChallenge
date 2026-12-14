class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int length[] = new int[1001];
        for(int i=0;i<trips.length;i++){
            length[trips[i][1]] += trips[i][0];
            length[trips[i][2]] -= trips[i][0];
        }

        for(int i=0;i<length.length;i++){
            capacity -= length[i];
            if(capacity<0) return false;
        }
        return true;
    }
}