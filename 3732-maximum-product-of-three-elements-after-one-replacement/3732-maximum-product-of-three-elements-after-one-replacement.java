class Solution {
    public long maxProduct(int[] nums) {
        long result = 1;
        long a=0, b=0;
        for(long num : nums){
            long currVal =  Math.abs(num);
            if(currVal > a){
                b = a;
                a = currVal;
            }else if(currVal > b){
                b = currVal;
            }
        }
        return a * b * 1_000_00;

         // int n = nums.length;
        // for(int i=0; i<n; i++){
        //     nums[i] = Math.abs(nums[i]);
        // }
        // Arrays.sort(nums);

        // return (long)nums[n-1] * nums[n-2] * 1_000_00;
    }
}