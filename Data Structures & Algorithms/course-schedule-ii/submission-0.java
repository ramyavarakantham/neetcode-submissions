class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>(numCourses);
        for(int i = 0; i < numCourses; i++){
            adjList.add(new ArrayList<>());
        }
        for(int[] pair:prerequisites){
            inDegree[pair[0]]++;
            adjList.get(pair[1]).add(pair[0]);
        }

        ArrayDeque<Integer> q = new ArrayDeque<>();
        for(int i=0; i < numCourses; i++){
            if(inDegree[i] == 0){
                q.offer(i);
            }
        }


        int[] order = new int[numCourses];
        int index = 0;
        while(!q.isEmpty()){
            int currNode = q.poll();
            order[index++] = currNode;
            for(int nei:adjList.get(currNode)){
                inDegree[nei]--;
                if(inDegree[nei] == 0){
                    q.offer(nei);
                }
            }
        }

        return index == numCourses? order:new int[0];


    }
}
