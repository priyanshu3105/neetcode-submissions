class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        
        //check for negative and out of bounds elements and assign them n+1
        for(int i=0;i<n;i++){
            if(nums[i]<=0 || nums[i]>n){ // don't forget to handle 0
                nums[i] = n+1;
            }
        }

        //Mark the present elements
        for(int i=0;i<n;i++){
            int num = Math.abs(nums[i]);// In this itreation we make them -ve thats y
            
            if(num > n) continue; // If elements are bigger than bounds we ignore
            // Here num cause in the previous loop we do (nums.length+1)

            if(nums[num-1]>0){// we need to mark the positive elements only
                nums[num-1] = -nums[num-1];//we are basically logging them with -ve vals
            }
        }

        //Find the 1st missing +ve element
        for(int i=0;i<n;i++){
            if(nums[i]>0){ //finding the 1st +ve element in the array
                return i+1; //returning the array index+1 as ans
            }
        }

        return nums.length+1; // if all the elements are present [1,2,3,4,5] -> O/P -> 6
    }
}