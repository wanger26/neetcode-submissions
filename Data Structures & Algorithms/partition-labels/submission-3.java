class Solution {
    public List<Integer> partitionLabels(String s) {

        // Time: O(n)
        // Space: O(1)
        int[] lastIndexOfChar = new int[26];

        for(int i = 0; i < s.length(); i++) {
            lastIndexOfChar[s.charAt(i) - 'a'] = i;
        }

        List<Integer> result = new ArrayList<>();

        int left = 0;
        int minIndex = -1;
        for(int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            minIndex = Math.max(minIndex, lastIndexOfChar[current-'a']);

            if(minIndex == i) {
                result.add(i - left + 1);
                left = i+1;
            }
        }

        return result;
    }
}
