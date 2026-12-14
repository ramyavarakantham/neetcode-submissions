class Solution {
    public int orangesRotting(int[][] grid) {
        ArrayDeque<int[]> q = new ArrayDeque<>();
        int numOfFreshFruits = 0;
        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] == 2){
                    q.offer(new int[]{row, col});
                } 
                if(grid[row][col] == 1){
                    numOfFreshFruits++;
                }
            }
        }
        int minutes = 0;
        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        while(!q.isEmpty() && numOfFreshFruits>0){
            minutes++;
            int size = q.size();
            for(int i = 0; i < size; i++){
                int[] loc = q.poll();

                for(int[] dir: dirs){
                    int row = loc[0] + dir[0];
                    int col = loc[1] + dir[1];
                    if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] != 1){
                        continue;
                    }
                    grid[row][col] = 2;
                    numOfFreshFruits--;
                    q.offer(new int[]{row, col});
                }
            }
        }

        return numOfFreshFruits > 0?-1:minutes;
    }
}
