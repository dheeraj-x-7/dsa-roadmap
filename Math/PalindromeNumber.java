/* problem ->
          Given an integer x, return true if x is a palindrome, and false otherwise.

    Solution -> find a reverse number and check the orignal and reverse number is equal or not
    Time Complexity -> O(N)
    Space Complexity -> O(1)
*/


class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        return x == reverse(x);
        
    }
    private int reverse(int x){
        int rev = 0;
        while(x!=0){
            int digit = x % 10;
            rev *= 10;
            rev += digit;
            x = x / 10;
        }
        return rev;
    }
}