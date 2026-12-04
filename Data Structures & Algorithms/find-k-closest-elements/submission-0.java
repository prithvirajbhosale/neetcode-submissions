class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0, right = arr.length -1;

        while((right-left+1) > k){
            int distLeft = Math.abs(arr[left] - x);
            int distRight = Math.abs(arr[right] - x);

            if(distLeft <= distRight){
                right --;
            }else{
                left ++;
            }

        }
        List<Integer> result = new ArrayList<>();

        for (int i = left; i<= right;i++){
            result.add(arr[i]);
        }
        return result;
    }
}

/*

Time: O(n − k) for shrinking, plus O(k) to build the result, so O(n) overall.
Space: O(1) extra, not counting the result list.


k=4
1 2 3 4 5 6 7 8 9 10
            x

so i will keep on making check on every step l =0 , r =arr.length
l = 1 r = 10 distance comparision 6 > 3 so left ++
l =2  r = 10 distance comparision 5 > 3 o left ++
.
.
l = 4 r = 10 distan = 3 >= 3 soo droop bigger right --


left = 0
    right = length of arr - 1

    // shrink until the window has exactly k numbers
    while (right - left + 1) > k:
        distLeft  = |arr[left]  - x|
        distRight = |arr[right] - x|

        if distLeft <= distRight:
            right--          // right is farther, or tie → drop right (keep smaller)
        else:
            left++           // left is farther → drop left

    // collect the window
    result = empty list
    for i from left to right (inclusive):
        add arr[i] to result

    return result


    soo after finishin left are right are thr index not numbser. iterate and get the nuber and return
 */