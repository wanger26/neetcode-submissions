class Solution {
    public String largestNumber(int[] nums) {
        String[] numsAsStrings = new String[nums.length];
        for(int i = 0; i < nums.length; i++) {
            numsAsStrings[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(numsAsStrings, (a,b) -> (b+a).compareTo(a+b));

        if(numsAsStrings[0].equals("0")) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        for(int i = 0; i < numsAsStrings.length; i++) {
            result.append(numsAsStrings[i]);
        }

        return result.toString();
    }
}