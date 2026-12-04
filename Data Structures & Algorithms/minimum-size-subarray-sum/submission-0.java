class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left =0;
        int sum =0;
        int minLength = Integer.MAX_VALUE;

        for(int right =0; right< nums.length; right++){

            sum += nums[right];

            while(sum >= target){
                minLength = Math.min(minLength, right-left+1);
                sum -= nums[left];
                left ++;
            }
            
        }
        if(minLength == Integer.MAX_VALUE){
                return 0;
            } 
        return minLength;
        
        /*

        function minSubArrayLen(target, nums):
    left = 0
    sum = 0
    minLength = MAX_VALUE

    for right from 0 to length of nums - 1:
        sum += nums[right]                         // grow: add new element

        while sum >= target:                       // window is valid → try shrinking
            minLength = min(minLength, right - left + 1)   // record before shrinking
            sum -= nums[left]                      // remove left element
            left++

    if minLength == MAX_VALUE:
        return 0
    return minLength
        
        */
    
    }
}





