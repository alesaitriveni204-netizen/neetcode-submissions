class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] arr=new int[2*nums.length];
        int n=nums.length;
        // for(int i=0;i<n;i++){
        //     arr[i]=nums[i];
        //     arr[i+n]=nums[i];
        // }
        int p1=0;
        int p2=n;
        while(p1<p2&&p2<2*n&&p1<n){
            arr[p1]=nums[p1];
            arr[p2]=nums[p1];
            p1++;
            p2++;
        }
        return arr;
    }
}