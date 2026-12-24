class Solution {
    public int nthUglyNumber(int n) {
        if(n == 1){
            return 1;
        }
        int[] res =new int[n];
        int i2=0, i3=0, i5=0;
        res[0] =1;
        for(int i =1;i<n;i++){
            int next = Math.min(res[i2]*2,Math.min(res[i3]*3,res[i5]*5));            
            res[i] =next;
            if(next == (res[i2]*2)){
                i2++;
            }
            if(next == (res[i3]*3)){
                i3++;
            }
            if(next == (res[i5]*5)){
                i5++;
            }
        }
        return res[n-1];
    }
}