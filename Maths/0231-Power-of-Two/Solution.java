class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0){
            return false;
        }
        int number = n & (n - 1);
        if(number == 0){
            return true;
        }
        else{
            return false;
        }
    }
}