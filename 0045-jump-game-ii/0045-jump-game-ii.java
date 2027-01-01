class Solution {
    public int jump(int[] nums) {
        int n = nums.length, 
        end = 0,
        max = 0,
        count = 0;
        for(int i=0;i<nums.length-1;i++){
            max=Math.max(max,i+nums[i]);
            if(i==end){
                count++;
                end =max;
            } 
            if(end>=nums.length-1){  
            break;
            }
        }
        return count;  
    }
}