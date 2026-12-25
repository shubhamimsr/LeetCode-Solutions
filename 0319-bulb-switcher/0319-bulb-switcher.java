class Solution {
    public int bulbSwitch(int n) {
        // if(n <= 1)
        //     return n == 0 ? 0 : 1;
        int result = (int)IntStream.range(1,n+1)
                                .filter(num -> {
                                    int sqrt = (int)Math.sqrt(num);
                                    return num == sqrt * sqrt;
                                })
                                .count();
                                // .get();
        System.out.println(result);
        return result;
    }
}

