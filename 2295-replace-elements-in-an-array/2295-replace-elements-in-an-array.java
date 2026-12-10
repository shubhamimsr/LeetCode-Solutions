class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for(int row[] : operations){        
            int curr = row[0];             
            int currIdx = map.get(curr);

            nums[currIdx] = row[1];
            map.remove(curr);
            map.put(row[1], currIdx);
        }
        
        System.out.println(map);
        return nums;
    }
}