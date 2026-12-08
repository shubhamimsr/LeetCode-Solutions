class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        // int preFixSum[] = new int[n + 1];
        long prefixSum[] = new long[n+1];
        
        prefixSum[0] = 0;
        for (int i=1; i<=n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
        }
        //    System.out.println(Arrays.toString(prefixSum));

        long totalSum = prefixSum[n];
        long minDiff = Integer.MAX_VALUE;
        long minIndex = 0;
        for (int i=0; i<n; i++) {
            long leftSum = prefixSum[i+1];
            long leftAvg = leftSum / (i+1);

            long rightCount = n-i-1;
            long rightAvg = (rightCount == 0) ? 0 : (totalSum - leftSum) / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
            // System.out.println(minIndex+" "+minDiff);

        }
        return (int)minIndex;
    }
}