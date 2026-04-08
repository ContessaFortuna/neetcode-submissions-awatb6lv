class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> chars = new HashMap<Character,Integer>();
        HashMap<Character,Integer> tChars = new HashMap<Character,Integer>();
        // t to hashmap
        for(int i=0;i<t.length();i++) {
            Character c = t.charAt(i);
            if(chars.containsKey(c)) {
                chars.put(c,chars.get(c)+1);
            } else {
                chars.put(c,1);
                tChars.put(c,0);
            }
        }

        // sliding window
        int slideStart = 0;
        int slideEnd = 0;
        Character cstart, cend;
        String minSubstring = null;
        while(slideEnd < s.length()) {
            cend = s.charAt(slideEnd);
            if(chars.containsKey(cend)) {
                System.out.println("Removing "+cend+" at position "+slideEnd);
                chars.put(cend,chars.get(cend)-1);
                if(chars.get(cend) == 0) {
                    chars.remove(cend);
                }
            } else if(tChars.containsKey(cend)) {
                tChars.put(cend,tChars.get(cend)+1);
                System.out.println(cend + ", " + tChars.get(cend));
            }
            slideEnd++;
            while(chars.isEmpty()) {
                String sub = s.substring(slideStart,slideEnd);
                System.out.println(sub);
                if(minSubstring == null || minSubstring.length() > sub.length()) {
                    minSubstring = sub;
                }
                cstart = s.charAt(slideStart);
                if(tChars.containsKey(cstart)) {
                    if(tChars.get(cstart)>0) {
                        tChars.put(cstart,tChars.get(cstart)-1);
                    } else {
                        chars.put(cstart,1);
                    }
                }
                slideStart++;
            }
        }
        return (minSubstring == null) ? "" : minSubstring;
    }
}
