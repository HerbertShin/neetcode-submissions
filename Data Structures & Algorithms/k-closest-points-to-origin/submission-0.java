class Solution {
    public record CoordinateDistance(int x, int y, double dist) {}

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<CoordinateDistance> queue = new PriorityQueue<>((p1, p2) -> Double.compare(p1.dist(), p2.dist()));
        int[][] result = new int[k][2];

        for (int[] pair : points) {
            double euclideanDist = Math.sqrt(Math.pow(pair[0], 2) + Math.pow(pair[1], 2));
            queue.add(new CoordinateDistance(pair[0], pair[1], euclideanDist));
        }

        for (int i = 0; i < k; i ++) {
            CoordinateDistance distCoord = queue.poll();
            result[i][0] = distCoord.x();
            result[i][1] = distCoord.y();
        }

        return result;
    }
}
