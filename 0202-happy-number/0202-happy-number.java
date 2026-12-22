class Solution {
    public boolean isHappy(int n) {
        if(n==1){
            return true;
        }
        if(n==4){
        return false;
        }
        int s=0;
        while(n!=0){
            int r=n %10;
            s=s+r*r;
            n/=10;
        }
        return isHappy(s);    
    }
}