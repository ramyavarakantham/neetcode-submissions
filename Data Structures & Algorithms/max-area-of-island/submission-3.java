class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max_area = 0;
        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] == 1){
                    max_area = Math.max(max_area, dfs(row, col, grid, 0));
                }
            }
        }
        return max_area;
    }

    int dfs(int row, int col, int[][] grid, int area){
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] == 0){
            return area;
        }

        grid[row][col] = 0;
        return 1 + dfs(row-1, col, grid, area) + dfs(row+1, col, grid, area) + dfs(row, col-1, grid, area) + dfs(row, col+1, grid, area);
    }
}
