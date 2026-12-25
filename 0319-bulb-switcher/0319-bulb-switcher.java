class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
        // int result = (int)IntStream.range(1,n+1)
        //                         .filter(num -> {
        //                             int sqrt = (int)Math.sqrt(num);
        //                             return num == sqrt * sqrt;
        //                         })
        //                         .count();
        // return result;
    }
}

