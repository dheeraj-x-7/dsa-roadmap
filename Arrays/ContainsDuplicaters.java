// probelm - (contains Duplicates) = >Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
// solution - i used hashset and its time complaxity o(n)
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