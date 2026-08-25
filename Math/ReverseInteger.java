/* problem ->
           Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside 
           the signed 32-bit integer range [-231, 231 - 1], then return 0.

Assume the environment does not allow you to store 64-bit integers (signed or unsigned).

    Solution -> extract digits and create a new number multply by ten to new number in every itration and make a reverse number
    Time Complexity -> O(N)
    Space Complexity -> O(1)
*/
class Solution {
    public int reverse(int x) {
        
        long y = 0;
        while(Math.abs(x)!=0){
            int digit = x%10;
            x /= 10;
            y *=10;
            y += digit;
             if (y > Integer.MAX_VALUE || y < Integer.MIN_VALUE)
                return 0;
        }
        return (int)y;
    }
}