class Solution {

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->{
            return Integer.compare(b[1], a[1]);
        });
        for(int i = 0; i < points.length; i++){
            int[] point = points[i];
            int distance = point[0]*point[0] + point[1]*point[1];
            pq.offer(new int[]{i, distance});
            if(pq.size() > k){
                pq.poll();
            }
        }
        List<int[]> res = new ArrayList<>();
        while(!pq.isEmpty()){
            res.add(points[pq.poll()[0]]);
        }

        return res.toArray(new int[0][]);

    }

}
