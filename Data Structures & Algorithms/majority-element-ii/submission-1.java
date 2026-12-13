class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(res.size()==0 || res.get(0)!=nums[i]){//imp
                int cnt = 0;
                for(int j=0;j<n;j++){
                    if(nums[i] == nums[j]){
                        cnt++;
                    }
                }
                // check if frequency is greater than n/3
                if(cnt>n/3){
                    res.add(nums[i]);
                }
            }
            // if result size is equal to 2 break out of loop
            if(res.size() == 2){
                break;
            }
        }
        return res;
    }
}