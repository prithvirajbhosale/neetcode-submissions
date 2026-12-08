class Solution {
    public String minWindow(String s, String t) {
        int [] tCount = new int[128];
        int [] windowCount = new int[128];

        for(char c : t.toCharArray()){
            tCount[c]++;
        }

        int left =0;
        int minLength = Integer.MAX_VALUE;
        int start =0;

        for(int right =0; right<s.length(); right++){
            windowCount[s.charAt(right)]++;

            while(ValidWindow(windowCount,tCount)){
                if((right-left+1) < minLength){
                    //its valid check for minlen
                    minLength = Math.min(minLength,(right-left+1));
                    start = left;

                }
                //shrik window by removing left
                    windowCount[ s.charAt(left) ]-- ;
                    left++;
            }
            
        }
              if(minLength ==Integer.MAX_VALUE){
                return "";
            }
        return s.substring(start,start+minLength);
    }

        private boolean ValidWindow(int[]windowCount, int []tCount){
            // as java doesnt have array,Contains, we are check if windowCount freq of element is less then required for us then false
            for (int c=0; c<127; c++){
                if(windowCount[c]< tCount[c]){
                    return false;
                }
            }
            return true;
        }
    }


/*
we need to keep 2 frequecy maps, but here it can be snall captiall any ascii so tCount[128]

now here i cant excatly match the arrays, as XYZ can be in YXAZ

so we will keep on adding right element to the window unitl it becomes valid, (def of valid is we have all the required frequecies)
Once valid we will keep shrinking left until it becomes invalid, bcoz we want to have the minimum substring

while doing this keep a minimum count
and at the end return a substring of lef, left+minimum else ""

//Pseudo code

function minWindow(s, t):
    tCount      = array of 128 zeros
    windowCount = array of 128 zeros

    // count what we need
    for each char c in t:
        tCount[c]++

    left = 0
    minLength = MAX_VALUE
    start = 0

    for right from 0 to s.length - 1:
        windowCount[ s[right] ]++                 // grow: add new char

        while ValidWindow(windowCount, tCount):   // window has everything → try shrinking
            if (right - left + 1) < minLength:    // record if shorter
                minLength = right - left + 1
                start = left

            windowCount[ s[left] ]--              // remove left char
            left++                                // shrink

    if minLength == MAX_VALUE:
        return ""
    return s.substring(start, start + minLength)


function ValidWindow(windowCount, tCount):
    for c from 0 to 127:
        if windowCount[c] < tCount[c]:
            return false
    return true

*/
