class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int ans = 3;                //it is possible for sure, that at least 2 elements(len = 2) will always be in AP, so '1 Replacement'(AP+1) is possible

        
        //Exploring 1+ Replacement 
        int currLen = 2;
        for(int i = 2; i<n; i++){
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
                currLen++;
            }else{
                currLen = 2;
            }
            ans = Math.max(ans, Math.min(currLen+1, n));
        }

        //what if merging occurs?
        for(int i = 1; i+1<n; i++){
            int gap = nums[i+1] - nums[i-1];
            //if distance between nums[i-1] & nums[i+1] of nums[i] is odd, then nums[i] cannot be replaced
            if(Math.abs(gap%2) == 1)      
                continue;
            
            int d = gap/2;

            if(nums[i] == nums[i+1] - d)
                continue;
            
            //search for a length at left till the value of d is same
            int leftLen = 1;
            for(int j=i-1; j >= 1 && nums[j]-nums[j-1] == d; j--){
                leftLen++;
            }

            //search for a length at right till the value of d is same
            int rightLen = 1;
            for(int j = i+1; j+1 < n && nums[j+1]-nums[j] == d; j++){
                rightLen++;
            }

            ans = Math.max(ans, leftLen + 1 + rightLen);
        }
        return ans;
    }
}