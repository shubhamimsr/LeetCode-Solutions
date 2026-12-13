import java.util.*;

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int len = nums.length;
        int max = Arrays.stream(nums)
                        .max()
                        .orElse(0);

        int cnt[] = new int[max+1];
        for(int n : nums){
            cnt[n]++; 
        }
        // System.out.println(Arrays.toString(cnt));        

        int ans[] = new int[len];
        int i = 0;
        while(i < len){
            for(int j=1; j<=max; j++){
                if(cnt[j] > 0){
                    ans[i++] = j;
                    cnt[j]--;
                    // i++;
                }
            }
        }
        return ans;
    }
}
// class Solution {
//     public int[] rearrangeArray(int[] nums) {
//         int n = nums.length;
//         SortedMap<Integer, Integer> map = new TreeMap<>();
//         for(int num:nums){
//             map.put(num, map.getOrDefault(num, 0)+1);
//         }
//         System.out.println(map);

//         PriorityQueue<Integer> minHeap = new PriorityQueue<>();
//         int ans[] = new int[n];

//         // for(int i=0; i<n; i++){
//         int i=0;
//         while(!map.isEmpty()){
//             Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            
//             while(it.hasNext()){
//                 Map.Entry<Integer, Integer> entry = it.next();

//                 if(entry.getValue() > 0){
//                     minHeap.add(entry.getKey());
//                     map.put(entry.getKey(), entry.getValue()-1);
//                     // i++;
//                 }

//                 // i++;
//                 while(!minHeap.isEmpty()){
//                     ans[i] = minHeap.poll();
//                     i++;
//                 }
//                 // i++;
//             }
//         }
//         System.out.println(map);
//         return ans;
//     }
// }