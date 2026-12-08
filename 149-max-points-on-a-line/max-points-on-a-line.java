import java.util.HashMap;

class Solution {
    public int maxPoints(int[][] points) {
        int pointCount = points.length;
        if (pointCount <= 2) return pointCount;

        int mostOnALine = 2;

        for (int start = 0; start < pointCount && mostOnALine < pointCount - start; start++) {
            HashMap<Integer, Integer> directionCount = new HashMap<>();

            for (int other = start + 1; other < pointCount; other++) {
                int deltaX = points[other][0] - points[start][0];
                int deltaY = points[other][1] - points[start][1];

                int commonFactor = findGcd(Math.abs(deltaX), Math.abs(deltaY));
                deltaX /= commonFactor;
                deltaY /= commonFactor;

                if (deltaX < 0 || (deltaX == 0 && deltaY < 0)) {
                    deltaX = -deltaX;
                    deltaY = -deltaY;
                }

                int directionId = deltaX * 40001 + deltaY;
                int pointsInDirection = directionCount.merge(directionId, 1, Integer::sum);

                if (pointsInDirection + 1 > mostOnALine) {
                    mostOnALine = pointsInDirection + 1;
                }
            }
        }
        return mostOnALine;
    }

    private int findGcd(int first, int second) {
        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }
        return first;
    }
}