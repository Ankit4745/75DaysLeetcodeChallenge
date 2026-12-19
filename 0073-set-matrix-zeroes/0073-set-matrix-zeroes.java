class Solution {

    private void row(int[][] matrix,int i ,int m){
        for(int j=0;j<m;j++){
            if(matrix[i][j] != 0){
                matrix[i][j] = -1000000000;
            }
        }
    }

     private void col(int[][] matrix,int i ,int n){
        for(int j=0;j<n;j++){
            if(matrix[j][i] != 0){
                matrix[j][i] = -1000000000;
            }
        }
    }
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j] == 0){
                    row(matrix,i,m);
                    col(matrix,j,n);
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j] == -1000000000){
                    matrix[i][j] =0;
                }
            }
        }
        
    }
}