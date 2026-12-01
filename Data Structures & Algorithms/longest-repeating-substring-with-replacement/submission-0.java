class Solution {
    public int characterReplacement(String s, int k) {
        int maxFreq = 0;
        int left = 0;
        Map<Character,Integer> map = new HashMap<>();
        int longest = 0;
        for(int right=0; right<s.length(); right ++){
            char c = s.charAt(right);

            map.put(c, map.getOrDefault(c,0)+1);
            maxFreq = Math.max(maxFreq,map.get(c));

            while((right-left +1) - maxFreq > k){ // right-left+1 == windowsize
            char out = s.charAt(left);
            map.put(out, map.get(out)-1);
            left++;

            }

            longest = Math.max(longest, (right-left +1));

        }
        return longest;
    }
}

/*


*/