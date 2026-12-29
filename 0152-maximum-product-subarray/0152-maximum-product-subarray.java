class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            int mul=1;
            for(int j=0;j<=i;j++){
                mul=mul*nums[i-j];
                max=Math.max(max,mul);
            }
        }
        return max;    }
}