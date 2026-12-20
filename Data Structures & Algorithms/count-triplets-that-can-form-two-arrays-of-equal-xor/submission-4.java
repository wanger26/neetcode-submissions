class Solution {
    public int countTriplets(int[] arr) {
        int result = 0;
        for(int i = 0; i < arr.length; i++) {
            int current = arr[i];
            for(int k = i + 1; k < arr.length; k++) {
                current ^= arr[k];
                if(current == 0) {
                    result += k - i;
                }
            }
        }
        return result;
    }
}
