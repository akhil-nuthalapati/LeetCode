class Solution {
    public int mySqrt(int x) {
        int high = x;
        int low = 0;
        int ans = 1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if((long)mid * mid > x){
                high = mid-1;
            }
            else{
                low = mid+1;
                ans = mid;
            }
        }
        return ans;
    }
}