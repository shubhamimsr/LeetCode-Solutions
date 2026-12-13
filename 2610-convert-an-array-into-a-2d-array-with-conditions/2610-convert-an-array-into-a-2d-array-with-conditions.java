class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        int n = nums.length;
        int max = Arrays.stream(nums)
                        .max()
                        .orElse(0);

        int [] cnt = new int[max+1];
        for(int num : nums){
            cnt[num]++;
        }
        // System.out.println(Arrays.toString(cnt));

        List<List<Integer>> ans = new ArrayList<>();
        int i = 0;
        while(i < n){
            List<Integer> currList = new ArrayList<>();
            for(int j=1; j<cnt.length; j++){
                if(cnt[j] > 0){
                    currList.add(j);
                    cnt[j]--;
                    i++;
                }
            }
            ans.add(currList);
        }
        return ans;
    }
}