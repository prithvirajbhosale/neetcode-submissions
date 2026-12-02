class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        if(m> s2.length()){
            return false;
        }

        //fill up the s1 frequecncy array
        int [] s1Count = new int[26];
        int [] windowCount = new int[26];
        for(int i=0; i<= m-1;i++){
            s1Count[s1.charAt(i)-'a']++;
            windowCount[s2.charAt(i) - 'a']++; // build first window of s2 too
        }

        if(Arrays.equals(s1Count,windowCount)){ /* make check here for //first window else it will get skipped */
            return true;
        }

        //slide the window acrosss rest of s2
        for(int i=m;i<s2.length(); i++){
                windowCount[s2.charAt(i) - 'a']++; // add new char
                windowCount[s2.charAt(i-m) - 'a']--; // old char leaves

                if(Arrays.equals(s1Count,windowCount)){
                    return true;
                }
        }

        return false;

    }
}

/*
though process

we have to check every permutation of s1 into s2, expensive
why dont we remove s2's substring and check for s1

now size of the s1 is fix, s1 will become our window

so for frequecy we have 26 characters so keep that in mind

every time you will remove 


*/
