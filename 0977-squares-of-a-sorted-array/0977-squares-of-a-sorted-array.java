class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int l = 0, 
            r = n-1;
        int result [] = new int[n];
        int i = n-1;

        while(l<=r){
            int lSqre = nums[l]*nums[l];
            int rSqre = nums[r]*nums[r];
            
            if(i < n && lSqre < rSqre){
                result[i--] = rSqre; 
                r--;
            }else{
                result[i--] = lSqre;
                l++;
            }
        }
        return result;
    }
}