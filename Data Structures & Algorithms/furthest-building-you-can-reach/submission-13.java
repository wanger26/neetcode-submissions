class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> maxBricks = new PriorityQueue<>((a,b) -> b - a);
        for(int i = 1; i < heights.length; i++) {
            int diff = heights[i] - heights[i-1];
            if(diff <= 0) {
                continue;
            }


            bricks -= diff;
            maxBricks.add(diff);

            if(bricks < 0 && ladders == 0) {
                return i - 1;
            } else if (bricks < 0) {
                ladders--;
                bricks += maxBricks.poll();
            }
        }

        return heights.length - 1;
    }
}
