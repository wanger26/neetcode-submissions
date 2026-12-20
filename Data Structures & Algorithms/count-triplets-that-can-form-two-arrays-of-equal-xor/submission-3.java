class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length;
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i = 1; i < n; i++) {
            prefix[i] = prefix[i-1] ^ arr[i];
        }

        int result = 0;
        for(int i = 0; i < n - 1; i++) {
            for(int j = i + 1; j < n; j++) {
                int target = prefix[j-1] ^ (i == 0 ? 0 : prefix[i-1]);
                for(int k = j; k < n; k++) {
                    int current = prefix[j-1] ^ prefix[k];
                    if(current == target) {
                        result++;
                    }
                }
            }
        }

        return result;
    }
}
