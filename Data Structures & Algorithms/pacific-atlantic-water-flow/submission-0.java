class Solution {
    
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] canFlowToPacific = new boolean[heights.length][heights[0].length];
        boolean[][] canFlowToAtlantic = new boolean[heights.length][heights[0].length];
        ArrayDeque<int[]> pq = new ArrayDeque<>();
        ArrayDeque<int[]> aq = new ArrayDeque<>();
        for(int row = 0; row < heights.length; row++){
            for(int col = 0; col < heights[0].length; col++){
                if(row == 0 || col == 0){
                    canFlowToPacific[row][col] = true;
                    pq.offer(new int[]{row, col});
                }
                if(row == heights.length-1 || col == heights[0].length-1){
                    canFlowToAtlantic[row][col] = true;
                    aq.offer(new int[]{row, col});
                }
            }
        }

        int[][] dirs = {{-1,0},{1,0}, {0,-1}, {0,1}};

        while(!pq.isEmpty()){
            int[] currCell = pq.poll();
            int row = currCell[0];
            int col = currCell[1];
            for(int[] dir:dirs){
                int nRow = row + dir[0];
                int nCol = col + dir[1];
                if(nRow < 0 || nRow >= heights.length || nCol < 0 || nCol >= heights[0].length || canFlowToPacific[nRow][nCol]){
                    continue;
                }
                if(heights[nRow][nCol] >= heights[row][col]){
                    canFlowToPacific[nRow][nCol] = true;
                    pq.offer(new int[]{nRow, nCol});
                }
            }
        }

        while(!aq.isEmpty()){
            int[] currCell = aq.poll();
            int row = currCell[0];
            int col = currCell[1];
            for(int[] dir:dirs){
                int nRow = row + dir[0];
                int nCol = col + dir[1];
                if(nRow < 0 || nRow >= heights.length || nCol < 0 || nCol >= heights[0].length || canFlowToAtlantic[nRow][nCol]){
                    continue;
                }
                if(heights[nRow][nCol] >= heights[row][col]){
                    canFlowToAtlantic[nRow][nCol] = true;
                    aq.offer(new int[]{nRow, nCol});
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        for(int row = 0; row < heights.length; row++){
            for(int col = 0; col < heights[0].length; col++){
                if(canFlowToPacific[row][col] && canFlowToAtlantic[row][col]){
                    result.add(Arrays.asList(row, col));
                }
            }
        }

        return result;
        
        
    }
}
