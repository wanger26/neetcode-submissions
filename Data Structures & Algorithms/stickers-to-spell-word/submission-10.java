class Solution {
    public int minStickers(String[] stickers, String target) {
        // t = target length, s = total sticker characters, k = number of stickers
        // M = number of distinct remaining-target states visited, at most 2^t
        // Time: O(s + t + k * M)
        // Auxiliary space: O(k + t + M)
        Map<String, Integer> memo = new HashMap<>();
        int[] allStickerLetterFrequency = new int[26];
        memo.put(Arrays.toString(allStickerLetterFrequency), 0);

        int[][] stickerLetterFrequency = new int[stickers.length][26];
        for (int i = 0; i < stickers.length; i++) {
            String sticker = stickers[i];
            for (int j = 0; j < sticker.length(); j++) {
                stickerLetterFrequency[i][sticker.charAt(j) - 'a']++;
                allStickerLetterFrequency[sticker.charAt(j) - 'a']++;
            }
        }

        int[] targetFrequency = new int[26];
        for (int i = 0; i < target.length(); i++) {
            if (allStickerLetterFrequency[target.charAt(i) - 'a'] == 0) {
                return -1;
            }
            targetFrequency[target.charAt(i) - 'a']++;
        }

        return dp(stickerLetterFrequency, targetFrequency, memo);
    }

    private int dp(
        int[][] stickerLetterFrequency, int[] targetFrequency, Map<String, Integer> memo) {
        String key = Arrays.toString(targetFrequency);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int result = Integer.MAX_VALUE;
        for (int[] sticker : stickerLetterFrequency) {
            boolean makeRecursvieCall = false;
            int[] nextTargetFrequency = targetFrequency.clone();
            for (int i = 0; i < 26; i++) {
                if (sticker[i] > 0 && nextTargetFrequency[i] > 0) {
                    makeRecursvieCall = true;
                    nextTargetFrequency[i] = Math.max(nextTargetFrequency[i] - sticker[i], 0);
                }
            }

            if (makeRecursvieCall) {
                result =
                    Math.min(result, 1 + dp(stickerLetterFrequency, nextTargetFrequency, memo));
            }
        }

        memo.put(key, result);
        return result;
    }
}
