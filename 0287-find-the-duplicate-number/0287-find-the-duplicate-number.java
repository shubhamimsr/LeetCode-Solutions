class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];

        slow = nums[slow];
        fast = nums[nums[fast]];

        while(slow!= fast){
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        System.out.println(slow+" "+fast);

        slow = nums[0];

        while(slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;

        // Set<Integer> set = new HashSet<>();
        // for(int num : nums){
        //     if(set.contains(num))
        //         return num;
        //     set.add(num);
        // }
        // return -1;
    }
}