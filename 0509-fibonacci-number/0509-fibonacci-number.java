class Solution {
    public int fib(int n) {
        int ans = 0;
        int last = 1;
        int slast = 0;
        if(n == 0){
            ans = 0;
        }
        else if(n == 1){
            ans = 1;
        }
        else if(n > 1){
            for(int i = 2;i<=n;i++){
                ans = last + slast;
                slast = last;
                last = ans;
            }
        }
        return ans;
    }
}