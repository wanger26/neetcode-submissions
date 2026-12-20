class Solution {
    public int maximumRemovals(String s, String p, int[] removable) {
        // Time: O(n log(k + 1))
        // Space: O(n)

        int[] removalOrder = new int[s.length()];
        Arrays.fill(removalOrder, Integer.MAX_VALUE);

        for (int i = 0; i < removable.length; i++) {
            removalOrder[removable[i]] = i;
        }

        int left = 0;
        int right = removable.length;
        int result = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (isSubsequence(s, p, removalOrder, mid)) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    private boolean isSubsequence(String s, String p,
                                  int[] removalOrder, int k) {
        int j = 0;

        for (int i = 0; i < s.length() && j < p.length(); i++) {
            if (removalOrder[i] >= k && s.charAt(i) == p.charAt(j)) {
                j++;
            }
        }

        return j == p.length();
    }
}