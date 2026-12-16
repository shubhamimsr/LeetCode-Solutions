class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int lastLength = 0;
        int maxLength = 0;
        
        int i = 0;
        while(i<n){
            int j = i;
            while(j+1 < n && nums[j] <= nums[j+1]){
                j++;
            }

            int currLength = j-i+1;
            maxLength = Math.max(maxLength, Math.min(currLength + 1, n));

            //CASE I: if nums[i] > nums[i-2] ==> Replace nums[i-1]
            boolean isReplacedLeft = i>=2 && nums[i] >= nums[i-2];

            //CASE II: nums[i-1] < nums[i+1] ==> Replace nums[i]
            boolean isReplacedRight = i>=2 && i+1<n && nums[i-1] <= nums[i+1];

            if(isReplacedLeft || isReplacedRight){
                maxLength = Math.max(maxLength, currLength + lastLength);
            }

            lastLength = currLength;
            i = j+1;
        }
        return maxLength;
    }
}