class Solution {
    public int arraySign(int[] nums) {
        int product = 1;
        for(int i =0;i<nums.length;i++){
            if(nums[i] == 0){
                product = 0;
                break;
            }
            else if(nums[i] < 0){
                product = -product;
            }
        }    
        return product;
    }
}