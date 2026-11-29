class Solution {
    public boolean xorGame(int[] nums) {
        int n=nums.length;
        if(n%2==0){
            return true;
        }
        int xor=0;
        for(int num : nums){
            xor ^=num;
        }
            return  xor==0;    
    }
}