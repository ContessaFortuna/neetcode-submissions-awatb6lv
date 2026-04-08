class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxSubLen = 0;
        HashSet<Character> uniques = new HashSet();
        while(right<s.length()) {
            while(uniques.contains(s.charAt(right))) {
                uniques.remove(s.charAt(left));
                left++;
            }
            uniques.add(s.charAt(right));
            maxSubLen = Math.max(right-left + 1, maxSubLen);
            right++;
        }
        return maxSubLen;
    }
}
