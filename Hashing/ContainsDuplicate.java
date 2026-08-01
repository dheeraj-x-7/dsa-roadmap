

/*
    question - > Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

  solution ->  store every value in hashset if any value already contain by set then return true
*/
package Hashing;
import java.util.HashSet;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hashset = new HashSet<Integer>();
        for(int i=0; i<nums.length;i++){
            if(hashset.contains(nums[i])) return true;
            hashset.add(nums[i]);
        }
        return false;
    }
}