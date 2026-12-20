class Solution {
    public int maxProduct(String s) {
        int n = s.length();

        Map<Integer, Integer> bitMaskToLength = new HashMap<>();
        for (int bitmask = 1; bitmask < Math.pow(2, n); bitmask++) {
            StringBuilder candidate = new StringBuilder();
            for (int i = 0; i < n; i++) {
                int offset = n - i - 1;
                if (((bitmask >> offset) & 1) == 1) {
                    candidate.append(s.charAt(i));
                }
            }

            if (isPalindrom(candidate.toString())) {
                bitMaskToLength.put(bitmask, candidate.length());
            }
        }

        int result = 0;
        for (Map.Entry<Integer, Integer> firstPalindrom : bitMaskToLength.entrySet()) {
            for (Map.Entry<Integer, Integer> secondPalindrom : bitMaskToLength.entrySet()) {
                if((firstPalindrom.getKey() & secondPalindrom.getKey()) == 0) {
                    result = Math.max(result, firstPalindrom.getValue() * secondPalindrom.getValue());
                }
            }
        }

        return result;
    }

    private boolean isPalindrom(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
