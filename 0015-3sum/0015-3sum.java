class Solution {
    List<List<Integer>> result;
    
    private void twoSum(int [] nums, int target, int i, int j){
        int n = nums.length;
        while(i < j){
           
            if(nums[i] + nums[j] > target){
                j--;
            }else if(nums[i] + nums[j] < target){
                i++;
            }else if(nums[i] + nums[j] == target){
                while(i < j && nums[i] == nums[i+1]) i++;
                while(i < j && nums[j] == nums[j-1]) j--;
               
                result.add(List.of( -target, nums[i], nums[j]));
                i++;
                j--;
               
            }
        }
    }

    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        result = new ArrayList<>();

        if(n < 3){
            return null;
        }
        Arrays.sort(nums);      //whenever you want to print the actual values of nums, sort the array, and if you want to print the indices, don't sort!
        
        for(int k = 0; k < n-2; k++){

            if(k > 0 && nums[k] == nums[k-1]){
                continue;
            }

            // n1+n2+n3 = 0
            // n2+n2    = -n1
            // here target is -n1
            int n1 = nums[k];
            int target = -n1;
            int i = k+1;
            int j = n-1;
            
            twoSum(nums, target, i, j);     //will determine the values of n2 & n3
        }
        return result;
    }
}