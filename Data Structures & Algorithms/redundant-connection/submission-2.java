class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] parent = new int[edges.length];
        for(int i = 0; i < edges.length; i++){
            parent[i] = i+1;
        }

        for(int[] edge:edges){
            if(!union(edge[0], edge[1], parent)){
                return edge;
            }
        }

        return new int[0];
    }

    int find(int node, int[] parent){
        if(parent[node-1] == node){
            return node;
        }
        return find(parent[node-1], parent);
    }

    boolean union(int node1, int node2, int[] parent){
        int root1 = find(node1, parent);
        int root2 = find(node2, parent);
        if(root1 != root2){
            parent[root2-1] = root1;
            return true;
        }
        return false;
        
    }
}
