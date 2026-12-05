class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int s=nums[0];
        int c=0;
        for(int i=1 ;i<nums.length;i++){
            s+=nums[i];
            if (s==0){
                c+=1;
            }
        }
        return c;
    }
}