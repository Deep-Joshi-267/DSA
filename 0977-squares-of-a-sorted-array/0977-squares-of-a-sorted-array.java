import java.util.*;
class Solution {
    public int[] sortedSquares(int[] nums) {
        int size = nums.length;
        int square;
        for(int i = 0;i<size;i++){
            square = nums[i]*nums[i];
            nums[i] = square;
            square = 0;
        }
        Arrays.sort(nums);
        return nums;
    }
}