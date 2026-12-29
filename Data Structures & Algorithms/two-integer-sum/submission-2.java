class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ind=new int[2];
        // HashMap<Integer,Integer> h=new HashMap<>();
        // for(int i=0;i<nums.length;i++){
        //     int re=target-nums[i];
        //     if(h.containsKey(re)){
        //         ind[0]=h.get(re);
        //         ind[1]=i;
        //     }
        //     else{
        //         h.put(nums[i],i);
        //     }
            
        // }
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    ind[0]=i;
                    ind[1]=j;
                }
            }
        }  
        return ind;
    }
}
