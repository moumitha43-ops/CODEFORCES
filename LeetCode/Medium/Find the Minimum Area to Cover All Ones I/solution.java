class Solution {
    public int minimumArea(int[][] grid) {
        int row_start = 1000;
        int row_end = 1000;
        int col_start = 0;
        int col_end = 0;
        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    row_start = Math.min(row_start,j);
                   
                }
                if(grid[i][grid[0].length-j-1]==1){
                    col_start = Math.max(col_start,grid[0].length-j-1);
                    
                }
            }
            
        }
        for(int i=0;i<grid[0].length;i++){
            for(int j=0;j<grid.length;j++){
                if(grid[j][i]==1){
                    row_end = Math.min(row_end,j);
                    col_end = Math.max(col_end,j);
                }
                
            }
            
        }
        
        return (col_start-row_start+1)*(col_end-row_end+1);
    }
}