class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] prefix = new int[n];
        for(int i=0;i<bookings.length;i++){
            int a = bookings[i][0]-1;
            int b = bookings[i][1];
            int count = bookings[i][2];

            for(int j = a; j< b;j++ ){
                prefix[j] += count;
            }
        }
        return prefix;
    }
}