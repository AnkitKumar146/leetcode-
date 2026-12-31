class Solution {
    public boolean canJump(int[] nums) {
        int fix =0;
        for(int i=0;i<nums.length;i++){
            if(i>fix){
                return false;
            }
            fix=Math.max(fix,i+nums[i]);
        }
        return true;
    }
}