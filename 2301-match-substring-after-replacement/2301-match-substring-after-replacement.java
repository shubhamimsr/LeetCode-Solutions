class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        Map<Character, Set<Character>> map = new HashMap<>();
        for(char row[] : mappings){
            map.computeIfAbsent(row[0], k -> new HashSet<>()).add(row[1]);
        }
        // System.out.println(map);


        for(int i=0; i<=(m-n); i++){    //sliding over s with length equals to n
            boolean isFound = true;

            for(int j=0; j<n; j++){     
                //check with every char from s[i] is equal to sub[j], if equal->inc. j or check in set if corresponding val is present for sub[j], else mark it as false/break (inner)loop 
                char ch1 = s.charAt(i+j);
                char ch2 = sub.charAt(j);

                if(ch1 != ch2 && (!map.containsKey(ch2) || !map.get(ch2).contains(ch1))){
                    isFound = false;
                    break;
                }
            }

            if(isFound){
                return true;
            }
        }
        
        return false;
    }
}

// import java.util.*;

// class Solution {
//     public boolean matchReplacement(String s, String sub, char[][] mappings) {
       

//         String updatedSub = updateString(sub, mappings);
//         if(s.contains(updatedSub)){
//             return true;
//         }
//         return false;
//     }

//     private String updateString(String sub, char[][] mappings){
//         // SortedMap<Character, Character> map = new TreeMap<>();
//         Map<Character, Set<Character>> map = new HashMap<>();
//         for(char[] row : mappings){

//             map.computeIfAbsent(row[0], k-> new HashSet<>()).add(row[1]);
//         }
//         System.out.println(map);

//         StringBuilder sb = new StringBuilder();
//         for(int i=0; i<sub.length(); i++){
//             char ch = sub.charAt(i);
//             if(map.containsKey(ch)){
//                 Set<Character> temp = map.get(ch);
//                 sb.append(temp.stream().findFirst().orElse(null));
//                 map.remove(ch);
//                 // System.out.println(map.remove(ch));
//             }else{
//                 sb.append(ch);
//             }
//             // map.remove(ch);
//         }   
//         System.out.println(sb.toString());
//         return sb.toString();
//     }
// }