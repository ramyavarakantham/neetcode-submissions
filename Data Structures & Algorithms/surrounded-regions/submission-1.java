class Solution {
    public void solve(char[][] board) {
        ArrayDeque<int[]> q = new ArrayDeque<>();
        boolean[][] safe = new boolean[board.length][board[0].length];
        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[0].length; col++){
                if((row == 0 || col == 0 || row == board.length-1 || col == board[0].length-1) && board[row][col] == 'O'){
                    q.offer(new int[]{row, col});
                    safe[row][col] = true;
                }
            }
        }

        
        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];
            for(int[] dir:dirs){
                int nRow = row + dir[0];
                int nCol = col + dir[1];
                if(nRow < 0 || nCol < 0 || nRow >= board.length || nCol >= board[0].length || board[nRow][nCol] == 'X' || safe[nRow][nCol]){
                    continue;
                }
                safe[nRow][nCol] = true;
                q.offer(new int[]{nRow, nCol});
            }
        }

        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[0].length; col++){
                if(row == 0 || col == 0 || row == board.length-1 || col == board[0].length-1){
                    continue;
                }
                if(board[row][col] == 'O' && !safe[row][col]){
                    board[row][col] = 'X';
                }
            }
        }
    }
}
