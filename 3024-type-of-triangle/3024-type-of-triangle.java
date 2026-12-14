class Solution {
    public String triangleType(int[] nums) {
        String t = " ";
        for(int i= 0;i<nums.length;i++){
            if(nums[0] + nums[1] <= nums[2] || nums[1] + nums[2] <= nums[0] || nums[0] + nums[2] <= nums[1]){
                t = "none";
            }
            else if(nums[0] == nums[1] && nums[1] == nums[2]){
                t = "equilateral";    
            }
            else if(nums[0] == nums[1] || nums[1] == nums[2] || nums[0] == nums[2]){
                t = "isosceles";
            }
            else{
                t = "scalene";
            }
        }
        return t;
    }
}