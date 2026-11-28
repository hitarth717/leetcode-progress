class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int current = 0;
        int i = 0;
        long dist = startFuel;

        while (dist < target) {
            while (i < stations.length && stations[i][0] <= dist) {
                maxHeap.offer(stations[i][1]);
                i++;
            }

            if (maxHeap.isEmpty()) {
                return -1;
            }

            dist += maxHeap.poll();
            current++;
        }

        return current;
    }
}