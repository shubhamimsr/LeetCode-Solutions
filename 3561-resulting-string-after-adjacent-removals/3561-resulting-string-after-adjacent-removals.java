class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> stack = new Stack<>();
        
        int i=0;
        while(i < n){
            if(!stack.isEmpty()){
                int curr = s.charAt(i)  - 'a';
                int peek = stack.peek() - 'a';

                if(((curr + 1) % 26 == peek) || (curr == (peek + 1) % 26)){   //will pop the last/top adjacent val from stack
                    stack.pop();
                    i++;
                    continue;
                }
            }
            stack.push(s.charAt(i));                        //keep adding the non adjacent vals to stack
            i++;
        }

        return (String) stack.stream()
                                .map(String::valueOf)
                                .collect(Collectors.joining());
    }
}