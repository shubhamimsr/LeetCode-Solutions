class Solution {
    private int n;
    private int k1;
    private long memo[];

    private long solve(int l, int [] prefixNum, int [] prefixCost){
        if(l == n){
            return 0;
        }
        if(memo[l] != -1){
            return memo[l];
        }

        long result = Long.MAX_VALUE;
        long costBeforeStart = (l > 0) ? prefixCost[l-1] : 0;    
        long remainingCost = prefixCost[n-1] - costBeforeStart;      //will return sum of prefixCost[l....n-1]

        for(int r = l; r < n; r++){     
            
            long subarrayCostSum = prefixCost[r] - costBeforeStart;            //cost sum of l....r

            //current subarray ==> l....r = X + Y
            long ans = (prefixNum[r] * subarrayCostSum) + (k1 * remainingCost);
            result = Math.min(result, ans + solve(r+1, prefixNum, prefixCost));
        }
        return memo[l] = result;

    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        k1 = k;

        int [] prefixNum = new int[n];
        int [] prefixCost = new int[n];

        prefixNum[0]  = nums[0];
        prefixCost[0] = cost[0];
        for(int i = 1; i < n; i++){
            prefixNum[i] = prefixNum[i-1] + nums[i];
            prefixCost[i] = prefixCost[i-1] + cost[i];
        }

        memo = new long[1000+1];
        Arrays.fill(memo, -1);

                //  (l,{prefixNum},{prefixCost})
        return solve(0, prefixNum, prefixCost);
    }

    
}