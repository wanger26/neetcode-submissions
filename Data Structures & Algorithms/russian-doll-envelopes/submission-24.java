class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        int n = envelopes.length;
        Arrays.sort(envelopes, (a, b) -> {
            int result = a[0] - b[0];
            if (result == 0) {
                return b[1] - a[1];
            }
            return result;
        });

        int[] tails = new int[n];
        int result = 0;

        for(int[] envelope : envelopes) {
            int height = envelope[1];
            int left = 0;
            int right = result;

            while(left < right) {
                int pivot = (left + right) / 2;

                if(tails[pivot] < height) {
                    left = pivot + 1;
                } else {
                    right = pivot;
                }
            }

            tails[left] = height;
            if(left == result) {
                result++;
            }
        }

        return result;
    }
}