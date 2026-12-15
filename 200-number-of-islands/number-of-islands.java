class Solution {
    public int numIslands(char[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int islands=0;
        for(int i =0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]=='1'){
                    islands ++;
                    dfs(i,j,grid);
                }
            }
        }
        return islands;
    }
    public void dfs(int row, int col, char[][] grid){
        int newRow=grid.length;
        int newCol=grid[0].length;
        if(row<0 || col<0|| newRow<=row || newCol<=col || grid[row][col]=='0'){
            return;
        }
        grid[row][col]='0';
        int[][] dir= new int[][]{{1,0},{0,1},{-1,0},{0,-1}};
        dfs(row+1,col,grid);
        dfs(row-1,col,grid);
        dfs(row,col+1,grid);
        dfs(row,col-1,grid);
    }
}