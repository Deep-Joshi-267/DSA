class Solution {
    public int countNegatives(int[][] grid) {
        int count = 0;
        int m = grid.length;    
        for(int i = 0;i<m;i++){
            int n = grid[i].length;
            for(int j = 0;j<n;j++){
                if(grid[i][j] < 0){
                    count += 1;
                }
            }
        }
        return count;
    }
}