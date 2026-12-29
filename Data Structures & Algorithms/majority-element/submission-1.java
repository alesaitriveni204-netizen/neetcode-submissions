class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        if(nums.length==0){
            return -1;
        }
        for(int n:nums){
            h.put(n,h.getOrDefault(n, 0)+1);
            if(h.getOrDefault(n, 0)>nums.length/2){
                return n;
            }
        }
        return -1;
    }
}