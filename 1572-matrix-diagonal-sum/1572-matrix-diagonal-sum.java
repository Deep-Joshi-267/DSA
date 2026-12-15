class Solution {
    public int diagonalSum(int[][] mat) {
        int output = 0;
        int m = mat.length;
        for(int i = 0;i<m;i++){
            int n = mat[i].length;
            for(int j = 0;j<n;j++){    
                if(i==j && j == i){
                    output += mat[i][j];
                }
                else if(i+j == n-1){
                    output += mat[i][j];
                }
            }
        }
        return output;
    }
}