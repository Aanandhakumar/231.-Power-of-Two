//231. Power of Two in java...


class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<=0) return false;
        return (n &(n-1))==0;
    }
}