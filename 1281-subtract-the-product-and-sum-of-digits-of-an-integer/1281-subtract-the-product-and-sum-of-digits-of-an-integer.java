class Solution {
    public int subtractProductAndSum(int n) {
        int[] arr = Integer.toString(n).chars().map(c -> c - '0').toArray();
        int product = 1;
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            product *= arr[i];
            sum += arr[i]; 
        }
        int ans = product - sum;
        return ans;
    }
}