class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;

        int[][] pairs = new int[n][2];
        for(int i = 0; i < n; i++) {
            pairs[i][0] = nums1[i];
            pairs[i][1] = nums2[i];
        }

        Arrays.sort(pairs, (a,b) -> b[1] - a[1]);

        PriorityQueue<Integer> minQueue = new PriorityQueue<>((a,b) -> a - b);
        long result = 0;
        long sum = 0;
        for(int i = 0; i < n; i++) {
            int num1 = pairs[i][0];
            int num2 = pairs[i][1];


            minQueue.add(num1);
            sum += num1;
            int nums2Min = num2;

            if(minQueue.size() < k) {
                continue;
            } else if(minQueue.size() > k) {
                sum -= minQueue.poll();
            }

            result = Math.max(result, sum * nums2Min);
        }

        return result;
    }
}
