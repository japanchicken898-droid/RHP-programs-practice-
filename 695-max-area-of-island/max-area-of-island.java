class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int maxArea=0;
        for(int i =0;i<row;i++){
            for(int j=0;j<col;j++){
                int area=dfs(i,j,grid);
                maxArea=Math.max(maxArea, area);
            }
        }
        return maxArea;
    }
    public int dfs(int row, int col, int[][]grid){
        int newRow=grid.length;
        int newCol=grid[0].length;
        if(row<0||col<0||row>=newRow||col>=newCol||grid[row][col]==0){
            return 0;
        }
        int area=1;
        grid[row][col]=0;
        area+= dfs(row+1,col,grid);
        area+= dfs(row-1,col,grid);
        area+= dfs(row,col+1,grid);
        area+= dfs(row,col-1,grid);
        return area;
    }
}