class Solution {
    public boolean canAliceWin(int[] nums) {
        boolean flag = false;
        int singleSum = 0;
        int doubleSum = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] < 10){
                singleSum = singleSum + nums[i];
            }
        }
        for(int i = 0;i<nums.length;i++){
            if(nums[i] >= 10){
                doubleSum = doubleSum + nums[i];
            }
        }
        if(singleSum > doubleSum){
            flag = true;
        }
        else if(singleSum < doubleSum){
            flag = true;
        }
        return flag;
    }
}