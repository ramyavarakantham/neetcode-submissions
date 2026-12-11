class Solution {
    class Pair {
        int row; 
        int col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public void islandsAndTreasure(int[][] grid) {
        ArrayDeque<Pair> q = new ArrayDeque<>();
        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] == 0){
                    q.offer(new Pair(row, col));
                }
            }
        }

        while(!q.isEmpty()){
            Pair curr = q.pollFirst();
            int row = curr.row;
            int col = curr.col;
            System.out.println(row + " "+ col);
            if(row < grid.length-1 && grid[row+1][col] == Integer.MAX_VALUE){
                grid[row+1][col] = grid[row][col]+1;
                q.offerLast(new Pair(row+1, col));
            }
            if(row > 0 && grid[row-1][col] == Integer.MAX_VALUE){
                grid[row-1][col] = grid[row][col]+1;
                q.offerLast(new Pair(row-1, col));
            }
            if(col > 0 && grid[row][col-1] == Integer.MAX_VALUE){
                grid[row][col-1] = grid[row][col]+1;
                q.offerLast(new Pair(row, col-1));
            }
            if(col < grid[0].length-1 && grid[row][col+1] == Integer.MAX_VALUE){
                grid[row][col+1] = grid[row][col]+1;
                q.offerLast(new Pair(row, col+1));
            }
        }
    }
}
