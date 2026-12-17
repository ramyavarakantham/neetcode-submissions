class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1){
            return false;
        }
        boolean[] visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>(n);
        for(int i = 0;  i < n; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge:edges){
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }

        if(!dfs(0,-1,visited, adjList)){
            return false;
        } 
        for(boolean seen:visited){
            if(!seen){
                return false;
            }
        }

        return true;
    }

    boolean dfs(int currNode, int parent, boolean[] visited, List<List<Integer>> adjList){
        if(visited[currNode]){
            return false;
        }
        visited[currNode] = true;
        for(int nei:adjList.get(currNode)){
            if(nei == parent){
                continue;
            }
            if(!dfs(nei, currNode, visited, adjList)){
                return false;
            }
        }
        return true;
    }
}
