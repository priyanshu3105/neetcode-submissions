class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int num : nums){
            count.put(num, count.getOrDefault(num,0)+1);
        }
        //{1 -> 3}
        //{2 -> 2}
        //{3 -> 1}

        //Creating the buckets
        List<Integer>[] bucket = new ArrayList[nums.length+1];

        //Initialize an empty list in each bucket
        for(int i=0;i<bucket.length;i++){
            bucket[i] = new ArrayList<>(); //
        }

        //Add each number to it's frequency bucket
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();

            bucket[freq].add(num);
        }

        //Prepare ab array of k results
        int[] res = new int[k];
        int index = 0;

        //Iterate over the bucket the highest freq till k times
        for(int i=bucket.length-1; i>=0; i--){
            for(int num: bucket[i]){
                res[index++] = num;
            
            //always check so that we do not go above k
            if(index == k){
                return res;
            }
            }
        }
        return res;
    }
}