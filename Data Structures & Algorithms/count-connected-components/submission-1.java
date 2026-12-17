class Solution {
    public int countComponents(int n, int[][] edges) {
        // if(edges.length == n-1){
        //     return 1;
        // }
        //dfs over 1 node-mark all nodes visited within that component- component++
        // iterate over visited array and dfs over another unvisited node - component++
        // repeat until all nodes are visited
        boolean[] visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>(n);
        for(int i = 0; i < n; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge:edges){
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }
        
        int numOfComponents = 0;
        for(int i = 0; i < visited.length; i++){
            if(!visited[i]){
                numOfComponents++;
                dfs(i, visited, adjList);
            }
        }

        return numOfComponents;
    }

    void dfs(int i, boolean[] visited, List<List<Integer>> adjList){
        if(visited[i]){
            return;
        }
        visited[i]= true;
        for(int nei:adjList.get(i)){
            dfs(nei, visited, adjList);
        }
    }
}
