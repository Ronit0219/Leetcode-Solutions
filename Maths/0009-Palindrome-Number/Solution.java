class Solution {
    public boolean isPalindrome(int x) {
        int rem =0, reverse=0, number=x;
        if(x <0){
            return false;
        }
        while(x!=0){
            rem= x%10;
            reverse= reverse*10 +rem;
            x= x/10;
        }
        
        if(reverse == number){
            return true;
        }
        else{
            return false;
        }
    }
}