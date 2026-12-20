class Solution {
    class Node {
        int index;
        double distance;

        Node(int index, double distance){
            this.index = index;
            this.distance = distance;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b)->{
            return Double.compare(b.distance, a.distance);
        });
        for(int i = 0; i < points.length; i++){
            int[] point = points[i];
            double distance = Math.sqrt(Math.pow(point[0], 2) + Math.pow(point[1], 2));
            pq.offer(new Node(i, distance));
            if(pq.size() > k){
                pq.poll();
            }
        }
        List<int[]> res = new ArrayList<>();
        while(!pq.isEmpty()){
            res.add(points[pq.poll().index]);
        }

        return res.toArray(new int[0][]);

    }

}
