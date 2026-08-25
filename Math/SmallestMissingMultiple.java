package Math;

/* problem ->
            Given an integer array nums and an integer k, return the smallest positive multiple of k that is missing from nums.

A multiple of k is any positive integer divisible by k.

    Solution -> use hashmap for storing all the multiple of k in array. 
    Time Complexity -> O(N)
    Space Complexity -> O(1)
*/
import java.util.HashSet;

class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            if(nums[i] % k == 0) set.add(nums[i]);
        }
        int m = 0;
        for(int i = 1; i <= 101; i++){
            if(set.contains(k*i)){
                continue;
            }
            else{
                m = k * i;
                break;
            }
        }
        return m;
        
    }
}
