class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        res[0] = 1; //0th value -> 1 for prefix
        for(int i=1;i<n;i++){
            res[i] = res[i-1]*nums[i-1]; //nums[i-1] -> because we want to exclude the current element
        }
        int postfix=1;
        for(int i=n-1;i>=0;i--){
            res[i] *= postfix;
            postfix *= nums[i];
        }
        return res;

    }
}  
