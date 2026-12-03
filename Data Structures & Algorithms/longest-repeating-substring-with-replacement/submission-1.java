class Solution {
    public int characterReplacement(String s, int k) {
        //have a left and maxFreq
        int left =0, maxFreq=0;

        //have a hashmap which will store the maxfreq
        Map<Character, Integer>map = new HashMap<>();
        int longest = 0;
        //start iterating
        for(int right = 0; right<s.length(); right++){
            char c = s.charAt(right);
        //check for char in map else put it 
        map.put(c,map.getOrDefault(c,0)+1);

        // update maxFreq
        maxFreq = Math.max(maxFreq,map.get(c));

        

        // while check for maxFreq - windowSize > k this means invalid 
        //window
        while((right-left +1)- maxFreq > k) {
            char out = s.charAt(left);
            map.put(out,map.get(out)-1);
            left++;
        }
        longest = Math.max(longest, (right-left+1));
        }
        //remove a char from left
        //increment left
        //keep a longes and calculete max between longes and window
        return longest;
        
    }
}
