/* Question - 
            Given an integer array nums sorted in non-decreasing order,
             return an array of the squares of each number sorted in non-decreasing order.
              */

class Solution {
     public static int[] sortedArray(int[] nums,int i, int j){
            int[] new_array = new int[j+1];
            int idx = j;
            while(i<=j){
                if(Math.abs(nums[i]) > Math.abs(nums[j])){
                    new_array[idx--] = nums[i++];
                }
                else{
                    new_array[idx--] = nums[j--];
                }

            }
            return new_array;
        }

    public int[] sortedSquares(int[] nums) {
               int[]  arr = sortedArray(nums,0,nums.length-1);
        int[] sq_arr =new int[nums.length] ;
        for(int i=0;i<nums.length;i++){
            sq_arr[i] = arr[i]*arr[i];
        }
        return sq_arr;
    }
}
