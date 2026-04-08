class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int maxSubLen = 0;
        int maxf = 0;
        HashMap<Character,Integer> chars = new HashMap<>();
        for(int r = 0; r < s.length(); r++) {
            System.out.println(chars);
            Character rChar = s.charAt(r);
            if(!chars.containsKey(rChar)) {
                chars.put(rChar,1);
            } else {
                chars.put(rChar,chars.get(rChar)+1);
            }
            maxf = Math.max(maxf,chars.get(s.charAt(r)));
            while((r - l + 1) - maxf > k) {
                chars.put(s.charAt(l),chars.get(s.charAt(l))-1);
                l++;
            }
            maxSubLen = Math.max(r - l + 1, maxSubLen);
        }
        return maxSubLen;
    }
}
